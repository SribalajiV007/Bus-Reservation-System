package Bus_Reserv;

import java.util.ArrayList;
import java.util.Scanner;

public class BusMain {
        static  Scanner s = new Scanner(System.in);
    public static void main(String[] args) {

        ArrayList<Bus> buses = new ArrayList<Bus>();
        ArrayList<Booking> bookings = new ArrayList<Booking>();


        buses.add(new Bus(7077,true,120));
        buses.add(new Bus(1281,false,40));
        buses.add(new Bus(1277,true,30));

        for(Bus b : buses){
            System.out.println(b);
        }

        int userOpt = 1;
        while(userOpt == 1){
            System.out.print("Enter 1 to Book , 2 To Exit : ");
            userOpt = s.nextInt();

            if(userOpt == 1){
                System.out.println("Booking");
            }
        }
    }
}
