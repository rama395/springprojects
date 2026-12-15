package javaprograms.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPool {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        for (int i = 1; i <= 5; i++) {
            int task = i;
            executorService.execute(() -> {
                System.out.println("Task" + task + " executed by " + Thread.currentThread().getName());
            });
        }
        executorService.shutdown();
    }
}
