 class PrimeT   Thread extends Thread {
    int limit;
    PrimeThread(int n) {
        limit = n;
    }
    public void run() {
        System.out.println("Prime numbers:");
        for (int i = 2; i <= limit; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

class OddThread extends Thread {
    int limit;
    OddThread(int n) {
        limit = n;
    }
    public void run() {
        System.out.println("Odd numbers:");
        for (int i = 1; i <= limit; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

class EvenThread extends Thread {
    int limit;
    EvenThread(int n) {
        limit = n;
    }
    public void run() {
        System.out.println("Even numbers:");
        for (int i = 1; i <= limit; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

public class thread {
    public static void main(String[] args) {
        int n = 20; // you can change or take input

        PrimeThread p = new PrimeThread(n);
        OddThread o = new OddThread(n);
        EvenThread e = new EvenThread(n);

        p.start();
        o.start();
        e.start();
    }
}
