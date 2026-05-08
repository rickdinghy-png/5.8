public class works {
    public static void main(String[] args) {
        Main drone1 = new Main("Jason fly",9999, 1);
        Main drone2 = new Main("Kevin fly", 20, 9999);
        bot bot1 = new bot("Rick fly", 111, "idle");
        bot bot2 = new bot("Ethan fly", 111, "delivering");
        System.out.println("drone");
        drone1.displayInfo();
        drone2.displayInfo();
        System.out.println("delivery bot~");
        bot1.displayInfo();
        bot2.displayInfo();
    }}