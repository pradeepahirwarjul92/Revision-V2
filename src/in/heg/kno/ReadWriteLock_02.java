package in.heg.kno;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;

//ReadWriteLock 
// ReadWriteLock allows multiple threads to read simultaneously but only one thread to write at a time.

class SharedData{
	
	private int data = 10;
	
	ReadWriteLock lock = new ReentrantReadWriteLock();
	
	void read() {
		
		lock.readLock().lock();
		
		try {
			System.out.println(data);
		}finally {
			lock.readLock().unlock();
		}
		
	}
	
	void write (int value) {
		lock.writeLock().lock();
		
		try {
			data = value;
		}finally {
			lock.writeLock().unlock();
		}
	}
	
}




class SharedDataV1 {

    int data = 10;

    StampedLock lock = new StampedLock();

    void readData() {

        long stamp = lock.tryOptimisticRead();

        int value = data;

        if (!lock.validate(stamp)) {

            stamp = lock.readLock();

            try {
                value = data;
            }
            finally {
                lock.unlockRead(stamp);
            }
        }

        System.out.println(value);
    }

    void writeData(int value) {

        long stamp = lock.writeLock();

        try {
            data = value;
        }
        finally {
            lock.unlockWrite(stamp);
        }
    }
}


class CounterV2 {

    ReentrantReadWriteLock lock =
        new ReentrantReadWriteLock();

    int count = 0;

    void read() {

        lock.readLock().lock();

        try {
            System.out.println(count);
        }
        finally {
            lock.readLock().unlock();
        }
    }

    void write() {

        lock.writeLock().lock();

        try {
            count++;
        }
        finally {
            lock.writeLock().unlock();
        }
    }
}
public class ReadWriteLock_02 {

}
