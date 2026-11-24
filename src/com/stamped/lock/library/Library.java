package com.stamped.lock.library;

import java.util.concurrent.locks.StampedLock;

public class Library {

	private String book = "Java Multithreading";

	private final StampedLock lock = new StampedLock();

	// 1. REGULAR READ LOCK
	public void readBook() {

		long stamp = lock.readLock();

		try {
			System.out.println(Thread.currentThread().getName() + " is reading: " + book);

		} finally {
			lock.unlockRead(stamp);
		}
	}

	// 2. WRITE LOCK
	public void updateBook(String newBook) {

		long stamp = lock.writeLock();

		try {
			System.out.println(Thread.currentThread().getName() + " is updating the book...");

			book = newBook;

			System.out.println("Book updated to: " + book);

		} finally {
			lock.unlockWrite(stamp);
		}
	}

	// 3. OPTIMISTIC READ
	public void optimisticRead() {

		long stamp = lock.tryOptimisticRead();

		// Read without taking a proper read lock
		String currentBook = book;

		System.out.println(Thread.currentThread().getName() + " is reading optimistically: " + currentBook);

		// Check whether a writer changed the data
		if (lock.validate(stamp)) {

			System.out.println(Thread.currentThread().getName() + " -> Read successful");

		} else {

			System.out.println(Thread.currentThread().getName() + " -> Data changed, reading again");

			// Take proper read lock
			stamp = lock.readLock();

			try {
				currentBook = book;

				System.out.println(Thread.currentThread().getName() + " -> Read again: " + currentBook);

			} finally {
				lock.unlockRead(stamp);
			}
		}
	}
}