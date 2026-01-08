public class Main {
    public static void main(String[] args) {
        Logger logger1 = new SimpleLogger();
        logger1.log("Hello");

        Logger logger2 = new SmartLogger();
        logger2.log("System start");
        logger2.log("System check");
        logger2.log("System Error");

    }
}
