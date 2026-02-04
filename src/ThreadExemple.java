public class ThreadExemple {

    public static void main(String[] args) {

        // Последовательно
        long startTime = System.currentTimeMillis();
        SequentialSum.calculate();
        long endTime = System.currentTimeMillis();
        System.out.println("Sequential time: " + (endTime - startTime) + " ms");

        // Параллельно
        long parallelStart = System.currentTimeMillis();

        MyTread t1 = new MyTread("Task-1", 1, 500_000);
        MyTread t2 = new MyTread("Task-2", 500_001, 1_000_000);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long parallelEnd = System.currentTimeMillis();
        System.out.println("Parallel time: " + (parallelEnd - parallelStart) + " ms");
    }
}


