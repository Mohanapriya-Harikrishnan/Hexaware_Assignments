package bank;
import java.sql.*;
import java.math.BigDecimal;
import java.util.concurrent.*;
public class App {
    static BigDecimal balance(int id)throws SQLException{
        try(Connection c=DBConnection.get();PreparedStatement s=c.prepareStatement("select balance from account where account_id=?")){
            s.setInt(1,id);try(ResultSet r=s.executeQuery()){if(!r.next())throw new SQLException("Missing account");return r.getBigDecimal(1);}
        }
    }
    static void verify(BigDecimal expected,BigDecimal actual){if(expected.compareTo(actual)!=0)throw new AssertionError(expected+" != "+actual);}
    public static void main(String[] args)throws Exception{
        var service=new TransferService();var amount=new BigDecimal("100.00");
        var before=balance(101);var receiver=balance(102);
        System.out.println("Before failed transfer: "+before+", "+receiver);
        try{service.transfer(101,999,amount);throw new AssertionError("Expected failure");}catch(SQLException e){if(!"45000".equals(e.getSQLState()))throw e;System.out.println("Rejected: "+e.getMessage());}
        verify(before,balance(101));verify(receiver,balance(102));System.out.println("JDBC rollback verified: "+balance(101)+", "+balance(102));
        try{service.transferUsingProcedure(101,999,amount);throw new AssertionError("Expected failure");}catch(TransferException e){if(!(e.getCause() instanceof SQLException s)||!"45000".equals(s.getSQLState()))throw e;System.out.println("Business exception: "+e.getMessage());}
        verify(before,balance(101));verify(receiver,balance(102));System.out.println("Procedure rollback verified");
        service.transfer(101,102,amount);service.transferUsingProcedure(101,102,amount);
        try(var pool=Executors.newVirtualThreadPerTaskExecutor()){
            var jobs=new java.util.ArrayList<Future<?>>();for(int i=0;i<10;i++)jobs.add(pool.submit(()->{service.transfer(101,102,amount);return null;}));for(var job:jobs)job.get();
        }
        verify(before.subtract(amount.multiply(BigDecimal.valueOf(12))),balance(101));verify(receiver.add(amount.multiply(BigDecimal.valueOf(12))),balance(102));
        System.out.println("Concurrent transfers verified: "+balance(101)+", "+balance(102));
        var cache=new AccountCache();try(var pool=Executors.newVirtualThreadPerTaskExecutor()){var jobs=new java.util.ArrayList<Future<?>>();for(int i=0;i<10;i++)jobs.add(pool.submit(()->cache.get(101)));for(var job:jobs)System.out.println(job.get());}
    }
}
