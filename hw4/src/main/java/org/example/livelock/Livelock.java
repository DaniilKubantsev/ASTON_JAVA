package org.example.livelock;

import java.util.concurrent.atomic.AtomicBoolean;

public class Livelock {
    private static final AtomicBoolean priority = new AtomicBoolean(true);

    private static final AtomicBoolean firstWants = new AtomicBoolean(true);
    private static final AtomicBoolean secondWants = new AtomicBoolean(true);

    public static void main(String[] args) {
        new Thread(() -> work(true, firstWants, secondWants), "T1").start();
        new Thread(() -> work(false, secondWants, firstWants), "T2").start();
    }

    private static void work(boolean me, AtomicBoolean iWant, AtomicBoolean otherWants) {
        String name = Thread.currentThread().getName();

        while (iWant.get()) {
            if (priority.get() != me) {
                Thread.yield();
                continue;
            }

            if (otherWants.get()) {
                System.out.println(name + ": уступаю ресурс");
                pause();                   // только для читаемого вывода
                priority.set(!me);
                Thread.yield();
                continue;
            }

            System.out.println(name + ": использую ресурс");
            iWant.set(false);
            priority.set(!me);
        }
    }

    private static void pause() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}