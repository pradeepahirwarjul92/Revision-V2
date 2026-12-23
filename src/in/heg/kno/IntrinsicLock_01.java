package in.heg.kno;

import java.util.concurrent.locks.ReentrantLock;

class MyClass {

	synchronized void printNumbers() {

		for (int i = 1; i <= 5; i++) {

			System.out.println(Thread.currentThread().getName() + " : " + i);

		}
		System.out.println();

	}

}

class Counter {

	int count = 0;

	void increment() {

		synchronized (this) {
			count++;
		}
	}

//2. ReentrantLock
//ReentrantLock is an explicit lock provided by Java.
class CounterV1 {

		ReentrantLock lock = new ReentrantLock();

		int count = 0;

		void increment() {

			lock.lock();

			try {
				count++;
			} finally {
				lock.unlock();
			}
		}

	}

class Test {

		static synchronized void display() {

			System.out.println(Thread.currentThread().getName());
		}
	}

public class IntrinsicLock_01 {
	
	public static void main(String[] args) {
		
		MyClass obj = new MyClass();
		
		Thread t1 = new Thread(
				() -> obj.printNumbers(),"Thread-1"
				);
		
		   Thread t2 = new Thread(
		            () -> obj.printNumbers(), "Thread-2"
		        );
		
		   t1.start();
		   t2.start();
		
	}

}
