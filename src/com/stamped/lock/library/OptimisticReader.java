package com.stamped.lock.library;

public class OptimisticReader extends Thread {

    private Library library;

    public OptimisticReader(Library library, String name) {
        super(name);
        this.library = library;
    }

    @Override
    public void run() {
        library.optimisticRead();
    }
}