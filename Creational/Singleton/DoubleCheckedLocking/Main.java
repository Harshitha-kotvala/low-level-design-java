class Main {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            Loader l1 = Loader.getInstance();
            System.out.println("Thread 1: " + l1);
        });

        Thread t2 = new Thread(() -> {
            Loader l2 = Loader.getInstance();
            System.out.println("Thread 2: " + l2);
        });

        Thread t3 = new Thread(() -> {
            Loader l3 = Loader.getInstance();
            System.out.println("Thread 3: " + l3);
        });

        t1.start();
        t2.start();
        t3.start();
    }
}