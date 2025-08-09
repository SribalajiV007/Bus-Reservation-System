package Bus_Reserv;

import java.util.*;

public class Booking {
    String passengerName;
    int busNo;
    Date date;

    public Booking(String name, int no, Date date){
        this.passengerName = name;
        this.busNo = no;
        this.date = date;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "passengerName='" + passengerName + '\'' +
                ", busNo=" + busNo +
                ", date=" + date +
                '}';
    }
}
