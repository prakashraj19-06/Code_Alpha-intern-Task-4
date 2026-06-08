import java.sql.SQLOutput;
import java.util.Scanner;

public class Hotel {

    static Scanner  scan = new Scanner(System.in);

    public static void main(String[] args) {
      menu();
    }

    public static void menu() {

        System.out.println(" ");
        System.out.println("----------Menu----------");
        System.out.println("1. View Rooms");
        System.out.println("2. Book Rooms");
        System.out.println("3. View Booking");
        System.out.println("4. Cancel Booking");
        System.out.println("5. Exist");
        System.out.println("------------------------");
        System.out.print("Enter your choice : ");
        int choice = scan.nextInt();

        switch(choice){
            case 1:
                viewRoom();
                menu();
                break;
            case 2:
                bookRoom();
                menu();
                break;
            case 3:
                viewBooking();
                menu();
                break;
            case 4:
                cancelBooking();
                menu();
                break;
            default:
                System.out.println(" ");
                System.out.println("Thank you");
                break;
        }
    }

    public static void viewRoom(){

        System.out.println(" ");
        System.out.println("|-Room no-|----Category----|-----Price-----|-----Status-----|");
        try {
            Room.viewRoomDB();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void bookRoom(){
        System.out.println(" ");
        System.out.print("Enter your Name : ");
        String customerName = scan.next();
        System.out.print("Room no : ");
        int customerRoom = scan.nextInt();

        System.out.println(" ");
        System.out.println("Room Details : ");
        try{
           Room.searchRoomById(customerRoom , customerName);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewBooking(){

        System.out.println(" ");
        System.out.println("|-Booking id-|------Name------|-Room no-|---Category---|---Price---|----Status----|");
        try {
            Booking.viewBookingDB();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void cancelBooking(){
        System.out.println(" ");
        System.out.println("==========Cancel Booking==========");

        System.out.print("Booking id : ");
        String bookId = scan.next();
        System.out.print("Room number : ");
        int roomNo = scan.nextInt();
        try {
            Booking.cancelBookingDB(bookId,roomNo);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Booking canceled !!!");

    }
}