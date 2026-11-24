package com.stamped.lock.library;

public class Main {

	public static void main(String[] args) {

		Library library = new Library();

		// Regular readers
		Reader r1 = new Reader(library, "Reader-1");
		Reader r2 = new Reader(library, "Reader-2");

		// Writer
		Writer w1 = new Writer(library, "Writer-1");

		// Optimistic reader
		OptimisticReader r3 = new OptimisticReader(library, "Optimistic-Reader");

		r1.start();
		r2.start();
		r3.start();
		w1.start();
	}
}