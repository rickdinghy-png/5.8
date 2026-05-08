public class Main {
    String name;
    double range;
    int batteryLife;
    public Main(String name, double range, int batteryLife) {
        this.name = name;
        this.range = range;
        this.batteryLife = batteryLife;
    }
    public void displayInfo() {
        System.out.println("drone name: " + name);
        System.out.println("  range: " + range + " km");
        System.out.println("  battery: " + batteryLife + "%");
        System.out.println("。。。。。。。。");
    }}