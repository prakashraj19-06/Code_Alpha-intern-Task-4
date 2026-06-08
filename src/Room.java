import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Room {

    public static void viewRoomDB() throws Exception{

        String querry = "SELECT * FROM room;";
        Connection con = Jdbc.getcon();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(querry);

        while(rs.next()) {
            System.out.printf("    "+"%-10d %-17s %-14d %-15s%n", rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4));
        }
        con.close();
    }

    public static void searchRoomById(int roomNo,String name) throws Exception{

        String querry = "SELECT * FROM room where room_no ="+ roomNo + ";";
        Connection con = Jdbc.getcon();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(querry);

        while(rs.next()) {
            if (rs.getString(4).equals("Available")) {
                System.out.println("Room NO   : " + rs.getInt(1));
                System.out.println("Room Type : " + rs.getString(2));
                System.out.println("Price     : " + rs.getInt(3));
                System.out.println("Status    : " + rs.getString(4));

                System.out.println(" ");
                System.out.print("Proceed to payment ? (y/n) :");
                String rawResult = Hotel.scan.next();
                String pay = rawResult.toLowerCase();

                if(pay.equals("y")){
                    System.out.println("Payment Successful!");
                    updateStatus(rs.getInt(1),"Booked");
                    Booking.insertBooking(name,rs.getInt(1),rs.getString(2),rs.getInt(3));
                    System.out.println("Booking confirmed !!");
                } else{
                    System.out.println("Payment Failed !");
                }
            }else {
                System.out.println("Sorry !...room no " + rs.getInt(1)+ " is already Booked ");
            }
        }
        con.close();
    }

    public static void updateStatus(int roomid,String status) throws Exception{
        String querry;
        if(status.equals("Booked")) {
             querry = "update room set room_status = 'Booked' where room_no = " + roomid + ";";
        } else{
            querry = "update room set room_status = 'Available' where room_no = " + roomid + ";";

        }
        Connection con = Jdbc.getcon();

        Statement st = con.createStatement();
         int rs = st.executeUpdate(querry);
    }

}