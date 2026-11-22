package com.methods.completable;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureMethodsDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        
        System.out.println("[Main] Starting checkout pipeline...\n");

        // 1. supplyAsync() - Starts an asynchronous task that returns a value
        CompletableFuture<Void> pipeline = CompletableFuture.supplyAsync(() -> {
            simulateDelay(1000);
            System.out.println("[" + Thread.currentThread().getName() + "] Step 1: Fetched user profile (Alice).");
            return "Alice";
        })
        
        // 2. thenApplyAsync() - Transforms the result of the previous step (1-to-1 mapping)
        .thenApplyAsync((user) -> {
            simulateDelay(800);
            System.out.println("[" + Thread.currentThread().getName() + "] Step 2: Retrieved order ID for " + user + ".");
            return "Order_99823"; // Transforms String (User) to String (Order ID)
        })
        
        // 3. thenComposeAsync() - Flattens nested futures (similar to flatMap) 
        // Use this when the next step ITSELF returns another CompletableFuture
        .thenComposeAsync((orderId) -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Step 3: Initiating payment service for " + orderId + "...");
            return processPaymentRemoteService(orderId); // Returns a new CompletableFuture<Boolean>
        })
        
        // 4. exceptionally() - Catches errors anywhere up the chain and provides a fallback value
        .exceptionally((exception) -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Error caught: " + exception.getMessage());
            System.out.println("[" + Thread.currentThread().getName() + "] Executing fallback logic...");
            return "Payment Failed (Fallback Triggered)"; // Graceful recovery value
        })
        
        // 5. thenAcceptAsync() - Consumes the final result (terminal step, returns void)
        .thenAcceptAsync((finalStatus) -> {
            System.out.println("[" + Thread.currentThread().getName() + "] Step 4: Final Invoice Status -> " + finalStatus);
        });

        // The main thread is completely free while the pipeline runs in the background!
        System.out.println("[Main] Pipeline built successfully. Main thread doing other things...\n");

        // Block main thread temporarily just to let daemon background worker threads finish printing
        Thread.sleep(4000);
        System.out.println("\n[Main] Program finished.");
    }

    // Helper method to simulate a remote independent service call
    private static CompletableFuture<String> processPaymentRemoteService(String orderId) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay(1200);
            // Toggle this to true to see how exceptionally() instantly intercepts errors!
            boolean simulateError = false; 
            if (simulateError) {
                throw new RuntimeException("Bank server timeout!");
            }
            return "Payment Successful for " + orderId;
        });
    }

    // Helper method to simulate network/DB delay
    private static void simulateDelay(long milliseconds) {
        try { Thread.sleep(milliseconds); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}

