public class bot {
    String name;
    int capacity;
    String status;
    public bot(String name, int capacity, String status) {
        this.name = name;
        this.capacity = capacity;
        this.status = status;
    }
    public void displayInfo() {
        System.out.println("deliveryBot name: " + name);
        System.out.println("  capacity: " + capacity + " kg");
        System.out.println("  status: " + status);
        System.out.println("~~~~~~~~~~~~~");
    }}