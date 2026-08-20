# Odd-Even Number Printing Using Java Threads

A simple Java multithreading example that demonstrates how **two threads can work together to print odd and even numbers sequentially from 1 to 100**.

The program uses Java's built-in thread synchronization mechanisms such as:

- `Thread`
- `Runnable`
- `synchronized`
- `wait()`
- `notify()`
- Shared resources
- Thread coordination

---

## 📌 Problem Statement

Create two threads:

- One thread should print **odd numbers**
- Another thread should print **even numbers**
- Numbers should be printed sequentially from **1 to 100**
- The two threads must coordinate with each other so that the output remains:

```text
1 - OddThread
2 - EvenThread
3 - OddThread
4 - EvenThread
5 - OddThread
...
99 - OddThread
100 - EvenThread
```

---

## 🏗️ Project Structure

```text
OddEvenThreads/
│
├── OddEvenThreads.java
└── README.md
```

---

## 🔑 Core Concepts

### 1. Shared Variable

The program maintains a single shared variable:

```java
private static int number = 1;
```

Both threads access and modify this variable.

The odd thread increments the number after printing an odd number, and the even thread does the same for even numbers.

Because the variable is shared between both threads, synchronization is required.

---

### 2. Shared Lock

The program creates a common lock object:

```java
private static final Object lock = new Object();
```

Both threads synchronize on this same object:

```java
synchronized (lock) {
    // critical section
}
```

This ensures that only one thread can execute the critical section at a time.

---

### 3. Odd Number Thread

The `OddNumber` class implements `Runnable`:

```java
public static class OddNumber implements Runnable
```

It checks whether the current number is odd:

```java
if (number % 2 == 1) {
    System.out.println(number + " - " + Thread.currentThread().getName());
    number++;
    lock.notify();
}
```

If the number is odd:

1. Print the number.
2. Increment `number`.
3. Notify the waiting thread.

If the number is even, the odd thread waits:

```java
lock.wait();
```

---

### 4. Even Number Thread

Similarly, the `EvenNumber` class implements `Runnable`.

It checks whether the current number is even:

```java
if (number % 2 == 0) {
    System.out.println(number + " - " + Thread.currentThread().getName());
    number++;
    lock.notify();
}
```

If the number is odd, the even thread waits:

```java
lock.wait();
```

---

## 🔄 How Thread Coordination Works

The execution starts with:

```java
number = 1;
```

Since `1` is odd:

```text
OddThread → prints 1
```

The odd thread then increments the number:

```text
number = 2
```

and calls:

```java
lock.notify();
```

Now the even thread can continue:

```text
EvenThread → prints 2
```

The process continues:

```text
OddThread  → 1
EvenThread → 2
OddThread  → 3
EvenThread → 4
OddThread  → 5
...
```

The threads continuously coordinate using:

```text
wait()
  ↓
Thread waits for its turn
  ↓
Other thread prints
  ↓
notify()
  ↓
Waiting thread gets a chance to continue
```

---

## 🔐 Why `synchronized` Is Required

Both threads access the same variable:

```java
number
```

Without synchronization, both threads could access and modify the variable at the same time.

The synchronized block:

```java
synchronized (lock) {
    ...
}
```

provides mutual exclusion and ensures that only one thread accesses the critical section at a time.

---

## ⏸️ Why `wait()` Is Used

`wait()` causes the current thread to release the lock and enter the waiting state.

For example, when the odd thread encounters an even number:

```java
lock.wait();
```

The odd thread waits until the other thread notifies it.

This prevents the odd thread from continuously running when it is not its turn.

---

## 🔔 Why `notify()` Is Used

After a thread prints its number and increments the shared variable, it calls:

```java
lock.notify();
```

This signals another waiting thread that it may continue execution.

For example:

```text
OddThread
   ↓
Print 1
   ↓
number = 2
   ↓
notify()
   ↓
EvenThread
   ↓
Print 2
```

---

## 🧵 Thread Creation

Two threads are created in the `main()` method:

```java
Thread oddThread = new Thread(new OddNumber(), "OddThread");
Thread evenThread = new Thread(new EvenNumber(), "EvenThread");
```

They are started using:

```java
oddThread.start();
evenThread.start();
```

Calling `start()` creates a new thread and eventually invokes the `run()` method of the corresponding `Runnable` object.

---

## ▶️ How to Run

### Prerequisites

Make sure Java is installed:

```bash
java -version
```

### Compile

```bash
javac OddEvenThreads.java
```

### Run

```bash
java OddEvenThreads
```

---

## 📤 Expected Output

```text
1 - OddThread
2 - EvenThread
3 - OddThread
4 - EvenThread
5 - OddThread
6 - EvenThread
7 - OddThread
8 - EvenThread
...
99 - OddThread
100 - EvenThread
```

> Note: Thread scheduling is controlled by the JVM/OS, so the exact timing of thread execution is not deterministic. The synchronization logic coordinates which thread proceeds based on whether the current number is odd or even.

---

## 🧠 Key Takeaways

This example demonstrates the following important Java multithreading concepts:

| Concept | Purpose |
|---|---|
| `Thread` | Creates and manages threads |
| `Runnable` | Defines the task executed by a thread |
| `synchronized` | Provides mutual exclusion |
| `wait()` | Makes a thread wait and release the lock |
| `notify()` | Wakes a waiting thread |
| Shared variable | Allows threads to work on common state |
| `start()` | Starts a new thread |
| `run()` | Contains the thread's execution logic |

---

## 🎯 Interview Concepts Covered

This small program is useful for understanding common Java interview questions:

1. What is a thread?
2. Difference between `Thread` and `Runnable`.
3. Why should we use `start()` instead of directly calling `run()`?
4. What is synchronization?
5. What is a race condition?
6. What is a critical section?
7. How does `wait()` work?
8. How does `notify()` work?
9. What happens to the lock when `wait()` is called?
10. Why must `wait()` and `notify()` be called inside a synchronized context?
11. Difference between `wait()`, `sleep()`, and `join()`.
12. What is thread coordination?

---

## 🚀 Possible Improvements

This implementation can be extended to explore more advanced concurrency concepts.

Possible improvements include:

- Replace `notify()` with `notifyAll()`
- Use `ReentrantLock`
- Use `Condition`
- Use `ExecutorService`
- Make the upper limit configurable
- Handle `InterruptedException` properly
- Improve thread termination logic
- Compare this approach with Java concurrency utilities

---

## 📚 Learning Goal

The main purpose of this project is to understand **how multiple threads can coordinate their execution while accessing shared data**.

It is a simple example, but the concepts demonstrated here are fundamental to building thread-safe Java applications.

---

## 👨‍💻 Author

**Ashutosh Maurya**

Java | Spring Boot | Backend Development

---

## ⭐ If This Helped

If you found this example useful for learning Java multithreading, consider giving the repository a ⭐.