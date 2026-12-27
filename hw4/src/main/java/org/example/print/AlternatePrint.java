package org.example.print;

public class AlternatePrint {
    private static final Object monitor = new Object();
    private static boolean turn = true;
    public static void main(String[] args) {
        new Thread(() -> print("1 ", true), "T1").start();
        new Thread(() -> print("2 ", false), "T2").start();
    }

    private static void print(String digit, boolean myTurn) {
        while (true) {
            synchronized (monitor) {
                while (turn != myTurn) {
                    try {
                        monitor.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.print(digit);
                turn = !myTurn;
                monitor.notify();
            }
        }
    }
}
