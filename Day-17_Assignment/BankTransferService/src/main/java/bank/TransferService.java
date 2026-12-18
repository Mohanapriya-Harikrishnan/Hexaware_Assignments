package bank;
import java.sql.*;
import java.math.BigDecimal;
public class TransferService {
    static void validate(int from,int to,BigDecimal amount){
        if(from==to || amount==null || amount.signum()<=0 || amount.stripTrailingZeros().scale()>2 || amount.compareTo(new BigDecimal("9999999999999.99"))>0)throw new IllegalArgumentException("Invalid transfer");
    }
    public void transfer(int from,int to,BigDecimal amount)throws SQLException{
        validate(from,to,amount);
        try(Connection c=DBConnection.get()){
            c.setAutoCommit(false);
            try {
                try(PreparedStatement d=c.prepareStatement("update account set balance=balance-? where account_id=? and balance>=?"); PreparedStatement r=c.prepareStatement("update account set balance=balance+? where account_id=?")){
                    d.setBigDecimal(1,amount);d.setInt(2,from);d.setBigDecimal(3,amount);
                    if(d.executeUpdate()!=1)throw new SQLException("Sender missing or insufficient balance","45000");
                    r.setBigDecimal(1,amount);r.setInt(2,to);
                    if(r.executeUpdate()!=1)throw new SQLException("Receiver missing","45000");
                }
                c.commit();
            }catch(SQLException|RuntimeException e){try{c.rollback();}catch(SQLException rollback){e.addSuppressed(rollback);}throw e;}
        }
    }
    public void transferUsingProcedure(int from,int to,BigDecimal amount)throws TransferException{
        validate(from,to,amount);
        try(Connection c=DBConnection.get();CallableStatement s=c.prepareCall("{call sp_transfer(?,?,?)}")){
            s.setInt(1,from);s.setInt(2,to);s.setBigDecimal(3,amount);s.execute();
        }catch(SQLException e){throw new TransferException("45000".equals(e.getSQLState())?e.getMessage():"Database transfer failed",e);}
    }
}
