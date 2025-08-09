package Bus_Reserv;

public class Bus {
    private int busNo;
    private boolean AC;
    private int capacity;

    public Bus(int no, boolean AC, int capacity){
        this.busNo = no;
        this.AC =AC;
        this.capacity = capacity;
    }

    public int getBusNo() {
        return busNo;
    }

    public boolean isAC() {
        return AC;
    }

    public void setAC(boolean AC) {
        this.AC = AC;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Bus No = " + busNo +
                ", AC = " + AC +
                ", Capacity = " + capacity ;
    }
}
