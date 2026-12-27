package org.example.deadlock;

public class Deadlock {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("T1 захватил A");
                pause();
                synchronized (lockB) {   // ждёт B, который держит T2
                    System.out.println("T1 захватил B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("T2 захватил B");
                pause();
                synchronized (lockA) {   // ждёт A, который держит T1
                    System.out.println("T2 захватил A");
                }
            }
        });

        t1.start();
        t2.start();
    }

    private static void pause() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}