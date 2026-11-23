package com.non.block.compleFuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.time.LocalTime;

public class CompletableFutureNonBlockingDemo 
{
	public static void main(String[] args) throws InterruptedException 
	{
		System.out.println("[" + LocalTime.now() + "] [" + Thread.currentThread().getName() + 
						"] Submitting task...");
		
//		ExecutorService es = Executors.newFixedThreadPool(5);

		CompletableFuture<String> cf =  CompletableFuture.supplyAsync(() -> {
			try 
			{
				Thread.sleep(2000); // Simulate a 2-second database call
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			return "Data fetched successfully!";
		}).thenApplyAsync(result -> {
			// CALLBACK POINT: This runs automatically when the data is ready
			System.out.println("[" + LocalTime.now() + "] [" + Thread.currentThread().getName()
					+ "] Callback executed: " + result);
			
			  return "Data fetched successfully!";
		}/* , es */ );
		
		System.out.println(cf.join());

		// NON-BLOCKING PROOF:
		System.out.println("[" + LocalTime.now() + "] [" + Thread.currentThread().getName()
				+ "] Main thread is free! Doing other useful work...");

		// Keep the application alive for 3 seconds just to let the background daemon
		// thread finish
		Thread.sleep(3000);
		
		System.out.println("Shut Down The Execcutors Serice");
//		es.shutdown();
	}
}
