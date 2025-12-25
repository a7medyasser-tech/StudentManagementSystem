package studentmanagementsystem;
import java.sql.Connection;

public interface IDatabase {
    Connection getConnection();
    void executeQuery(String query);
    
}
