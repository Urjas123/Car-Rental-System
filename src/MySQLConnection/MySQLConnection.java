package MySQLConnection;
import java.sql.*;

public class MySQLConnection {
    static boolean Connected = false;

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/carrentalsystem", "root", "");
        if(con!=null){Connected=true;}
    }
    public static boolean isConnected()
    {
        if(Connected==true)
        return true;
        return false;
    }

}
