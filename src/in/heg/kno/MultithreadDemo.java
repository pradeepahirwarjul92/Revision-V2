
package in.heg.kno;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Way 1: Creating a Thread by extending Thread class
// We override run() to define the task that the thread will execute.
class MyThread extends Thread {

	@Override
	public void run() {

		// Returns the currently executing thread's name.
		System.out.println(Thread.currentThread().getName());

		System.out.println("MyThread Thread running");
	}
}

// Way 2: Creating a Task by implementing Runnable interface
// Runnable represents a task that does not return any result.
class MyTask implements Runnable {

	@Override
	public void run() {

		// Executes the task using the thread assigned to it.
		System.out.println(Thread.currentThread().getName() + " MYTASK");
	}
}

public class MultithreadDemo {

	public static void main(String[] args) {

		// ------------------------------------------------
		// WAY 1: Using Thread class (extends Thread)
		// ------------------------------------------------

		// Create an object of MyThread.
		MyThread t1 = new MyThread();

		// start() creates a new thread of execution.
		// JVM invokes the run() method on that thread.
		t1.start();

		// ------------------------------------------------
		// WAY 2: Using Runnable interface
		// ------------------------------------------------

		// Create a task object implementing Runnable.
		MyTask myTask = new MyTask();

		// Pass the Runnable task to the Thread constructor.
		Thread t2 = new Thread(myTask);

		// Starts a new thread and executes myTask.run().
		t2.start();

		// ------------------------------------------------
		// WAY 3: Using Lambda Expression with Runnable
		// ------------------------------------------------

		// Runnable is a functional interface.
		// Lambda provides its implementation without creating
		// a separate class.
		Thread t3 = new Thread(() -> {

			System.out.println(Thread.currentThread().getName());

			System.out.println("Running using Lambda");

		});

		// Starts a new thread and executes the lambda task.
		t3.start();

		// ------------------------------------------------
		// WAY 4: Using Callable, ExecutorService and Future
		// ------------------------------------------------

		// Creates an ExecutorService with a single worker thread.
		ExecutorService executor = Executors.newSingleThreadExecutor();

		// Callable represents a task that returns a result.
		// Unlike Runnable, Callable can return a value
		// and throw checked exceptions.
		Callable<Integer> task = () -> {

			return 100 + 200;
		};

		// submit() sends the Callable task to the executor.
		// Future represents the result that will be available
		// when the task completes.
		Future<Integer> future = executor.submit(task);

		try {

			// get() waits until the task completes
			// and then returns its result.
			System.out.println(future.get());

		} catch (Exception e) {

			// Handles exceptions occurring during task execution
			// or while retrieving the result.
			e.printStackTrace();

		} finally {

			// Initiates an orderly shutdown.
			// Previously submitted tasks are allowed to finish.
			executor.shutdown();
		}

		// ------------------------------------------------
		// WAY 5: Using ExecutorService with Fixed Thread Pool
		// ------------------------------------------------

		// Creates a thread pool containing 2 worker threads.
		// These threads can be reused for multiple tasks.
		ExecutorService executor2 = Executors.newFixedThreadPool(2);

		// Submit Task 1 for asynchronous execution.
		executor2.submit(() -> System.out.println("Task 1"));

		// Submit Task 2 for asynchronous execution.
		executor2.submit(() -> System.out.println("Task 2"));

		// No new tasks will be accepted after shutdown().
		// Already submitted tasks will complete.
		executor2.shutdown();

		// ------------------------------------------------
		// WAY 6: Using CompletableFuture
		// ------------------------------------------------

		// supplyAsync() executes the supplied task asynchronously.
		// By default, it uses the ForkJoinPool.commonPool().
		// CompletableFuture represents the result of
		// an asynchronous computation.
		CompletableFuture<String> futureV2 = CompletableFuture.supplyAsync(() -> {

			return "Task completed";
		});

		// join() waits for completion and returns the result.
		// Unlike get(), join() does not require checked
		// InterruptedException or ExecutionException handling.
		System.out.println(futureV2.join());

	}
}
