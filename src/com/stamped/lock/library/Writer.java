package com.stamped.lock.library;

public class Writer extends Thread {

	private Library library;

	public Writer(Library library, String name) {
		super(name);
		this.library = library;
	}

	@Override
	public void run() {

		library.updateBook("Advanced Java Multithreading");
	}
}