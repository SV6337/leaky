import java.util.Scanner;

public class LeakyBucket {
    public static void main(String[] args) throws InterruptedException {
        int n, incoming, outgoing, store = 0, bucketSize;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter bucket size, outgoing rate, number of inputs:");
        bucketSize = scan.nextInt();   // maximum bucket capacity
        outgoing = scan.nextInt();     // how many packets can leave at a time
        n = scan.nextInt();            // number of inputs (rounds)

        while (n != 0) {
            System.out.println("Enter incoming packet size:");
            incoming = scan.nextInt();

            System.out.println("Incoming size is " + incoming);

            // If incoming packets fit in bucket
            if (incoming <= (bucketSize - store)) {
                store += incoming;
                System.out.println("Bucket buffer size is " + store + " out of " + bucketSize);
            } else {
                // Overflow → packet loss
                System.out.println("Packet loss: " + (incoming - (bucketSize - store)));
                store = bucketSize;
                System.out.println("Bucket buffer size is " + store + " out of " + bucketSize);
            }

            // Send outgoing packets
            if (store >= outgoing) {
                store -= outgoing;
            } else {
                store = 0;
            }

            System.out.println("After outgoing: " + store + " packets left out of " + bucketSize + " in buffer");

            n--; // decrease number of inputs
            Thread.sleep(1000); // wait 1 second to simulate time
        }

        scan.close();
    }
}
