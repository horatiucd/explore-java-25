package com.hcd.jep502;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class StableValues {

    static class User {

        private final StableValue<String> id = StableValue.of();
        private final String name;

        public User(String name) {
            this.name = name;
        }

        public String id() {
            return id.orElseSet(() -> UUID.randomUUID().toString());
        }

        public String name() {
            return name;
        }

        @Override
        public String toString() {
            return name + " (" + id() + ")";
        }
    }

    private record Task(CountDownLatch latch, Runnable runnable) implements Runnable {
        @Override
        public void run() {
            try {
                latch.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            runnable.run();
        }
    }

    void main() {
        var user1 = new User("HCD");
        IO.println("Created " + user1);

        var user2 = new User("Andrei");
        IO.println("Created " + user2);

        IO.println("User's unique identifiers are: " + user1.id() + ", " + user2.id());

        var user = new User("Concurrent User");

        var latch = new CountDownLatch(1);
        try (ExecutorService exec = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<?> result1 = exec.submit(new Task(latch,
                    () -> IO.println("Task1 - Id: " + user.id() + " at " + System.currentTimeMillis())));

            Future<?> result2 = exec.submit(new Task(latch,
                    () -> IO.println("Task2 - Id: " + user.id() + " at " + System.currentTimeMillis())));

            Future<?> result3 = exec.submit(new Task(latch,
                    () -> IO.println("Task3 - Id: " + user.id() + " at " + System.currentTimeMillis())));

            latch.countDown();

            result1.get();
            result2.get();
            result3.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
