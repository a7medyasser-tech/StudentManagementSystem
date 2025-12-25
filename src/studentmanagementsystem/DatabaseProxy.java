package studentmanagementsystem;

import java.sql.Connection;

   public class DatabaseProxy implements IDatabase {
    private DatabaseConnection realDB = null;
    private boolean isLogin;

    public DatabaseProxy(boolean isLogin) {
        this.isLogin = isLogin;
    }
    @Override
    public Connection getConnection() {
        if (!isLogin) {
            System.out.println("Access denied! You are not allowed to access the database.");
            return null;
        }
        System.out.println("Logging: User accessed the database.");
        // استخدام Singleton بدل new
        if (realDB == null) {
            realDB = DatabaseConnection.getInstance();
        }
        return realDB.getConnection();
    }
    @Override
    public void executeQuery(String query) {
        if (!isLogin) {
            System.out.println("Access denied! Cannot execute query.");
            return;
        }

        if (realDB == null) {
            realDB = DatabaseConnection.getInstance();
        }

        System.out.println("Executing query via proxy: " + query);
        realDB.executeQuery(query);
    }
}
