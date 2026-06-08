import java.sql.Connection;
import java.sql.DriverManager;

public class Jdbc {

    public static Connection getcon() throws Exception{
        String url ="jdbc:mysql://localhost:3307/HotelReservation";
        String username = "root";
        String password ="password";

        return DriverManager.getConnection(url,username,password);

    }

}