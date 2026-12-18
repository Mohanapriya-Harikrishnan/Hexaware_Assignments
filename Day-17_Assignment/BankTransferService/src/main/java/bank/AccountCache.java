package bank;
import java.sql.*;
import java.util.concurrent.*;
public class AccountCache {
    public record Account(int id,String name){}
    private final ConcurrentHashMap<Integer,Account> cache=new ConcurrentHashMap<>();
    public Account get(int id)throws SQLException{
        try{return cache.computeIfAbsent(id,this::load);}catch(CompletionException e){if(e.getCause() instanceof SQLException s)throw s;throw e;}
    }
    private Account load(int id){
        try(Connection c=DBConnection.get();PreparedStatement s=c.prepareStatement("select account_name from account where account_id=?")){
            s.setInt(1,id);try(ResultSet r=s.executeQuery()){System.out.println("Database lookup: "+id);return r.next()?new Account(id,r.getString(1)):null;}
        }catch(SQLException e){throw new CompletionException(e);}
    }
    public void invalidate(int id){cache.remove(id);}
}
