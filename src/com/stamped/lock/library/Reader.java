package com.stamped.lock.library;

public class Reader extends Thread {

    private Library library;

    public Reader(Library library, String name) {
        super(name);
        this.library = library;
    }

    @Override
    public void run() {
        library.readBook();
    }
}