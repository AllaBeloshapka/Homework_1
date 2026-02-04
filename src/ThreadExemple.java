public class ThreadX {

    public static void main(String[] args) {

        System.out.println("Start!");

        // 1. Последовательно (без потоков)
        SequentialSum.calculate();

        // 2. Параллельно (с потоками)
        MyTread thread1 = new MyTread("Task-1");
        MyTread thread2 = new MyTread("Task-2");

        thread1.start();
        thread2.start();

        System.out.println("Finish!");
    }
}

