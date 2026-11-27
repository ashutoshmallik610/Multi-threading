package com.executer.service1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MyThread extends Thread
{
	int taskId;

	public MyThread(int taskId) {
		super();
		this.taskId = taskId;
	}
	@Override
	public void run()
	{
		System.out.println("MyThread.run()...Task is : "+taskId+" ["+Thread.currentThread().getName()+"].");
	}
}

public class Driver {

	public static void main(String[] args) {
		
		ExecutorService executorService = Executors.newFixedThreadPool(5);
				
		for(int i = 0; i < 10; i++)
		{
			MyThread task = new MyThread(i);
			
			executorService.execute(task);
		}
		
		executorService.shutdown();
	}
}
