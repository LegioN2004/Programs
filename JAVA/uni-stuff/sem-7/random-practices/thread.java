class MyThread2 extends Thread {
    public void run() {
        System.out.println("Thread2 is running");
        for (int i = 0; i < 100; i++) {
            System.out.println("Thread2 is running" + i + " times");
        }
    }
}

class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
        for (int i = 0; i < 100; i++) {
            System.out.println("Thread is running" + i + " times");
        }
    }
}

class thread {
    public static void main(String[] args) {

        MyThread t = new MyThread();
        MyThread2 u = new MyThread2();

        t.start();
        u.start();
    }
}
