import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Booking {

    public static void insertBooking(String name, int room_no, String room_type,int price) throws Exception{

        String bookId = bookingId();

        String querry = "INSERT INTO booking VALUES (?,?,?,?,?,'Booked');";

        Connection con = Jdbc.getcon();
        PreparedStatement pst = con.prepareStatement(querry);

        pst.setString(1,bookId);
        pst.setString(2,name);
        pst.setInt(3,room_no);
        pst.setString(4,room_type);
        pst.setInt(5,price);

        int row = pst.executeUpdate();

        con.close();
    }

    public static String bookingId(){
        String querry = "select coalesce(max(cast(substring(booking_id,2) as unsigned)),0) + 1 from booking ;" ;

        try(
          Connection con = Jdbc.getcon();
          PreparedStatement pst = con.prepareStatement(querry);
            ResultSet rs = pst.executeQuery()
        ){ if(rs.next()){
             int nextId = rs.getInt(1);
             return String.format("B%03d",nextId);
           }
        } catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }

    public static void viewBookingDB() throws Exception{

        String querry = "SELECT * FROM booking;";
        Connection con = Jdbc.getcon();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(querry);

        while(rs.next()) {
            System.out.printf("    "+"%-13s %-15s %-9d %-14s %-12d %-10s%n",rs.getString(1),rs.getString(2), rs.getInt(3), rs.getString(4), rs.getInt(5), rs.getString(6));
        }
        con.close();
    }

    public static void cancelBookingDB(String bookid ,int room_no) throws Exception {

        String querry = "delete from booking where booking_id = '" + bookid + "';";
        Connection con = Jdbc.getcon();

        Statement st = con.createStatement();
        int rs = st.executeUpdate(querry);

        con.close();
        Room.updateStatus(room_no,"Available");
    }
}