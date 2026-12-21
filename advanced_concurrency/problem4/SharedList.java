package advanced_concurrency.problem4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

// Protect a shared list with a ReentrantLock.
public class SharedList {
    private final List<String> items = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public void add(String s) {
        lock.lock();
        try {
            items.add(s);
        } finally {
            lock.unlock();
        }
    }

    public boolean tryAdd(String s) throws InterruptedException {
        if (lock.tryLock(500, TimeUnit.MILLISECONDS)) {
            try {
                items.add(s);
                return true;
            } finally {
                lock.unlock();
            }
        }
        return false;
    }

    public int size() {
        lock.lock();
        try {
            return items.size();
        } finally {
            lock.unlock();
        }
    }
}

class Main {
    public static void main(String[] args) throws InterruptedException{
        int threads = 4, perThread = 100_000;
        SharedList list = new SharedList();
        List<Thread> ts = new ArrayList<>();
        for (int t = 0; t < threads; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < perThread; i++) list.add("x");
            });
            ts.add(th);
            th.start();
        }
        for (Thread th : ts) th.join();     
        System.out.println(list.size() + " / " + (threads * perThread));
        
    }
}