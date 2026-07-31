package pkg;

public class ConsumerCoordinator {

    private int records;

    public void coordinate() {
        System.out.println("coordinating");
    }

    public void pollOnce() {
        records = records + 1;
        System.out.println("polling " + records + " records");
        if (records > 10) {
            records = 0;
        }
    }
}
