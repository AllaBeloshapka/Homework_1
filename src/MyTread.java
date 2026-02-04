public class MyTread extends Thread {

    private final int start;
    private final int end;

    public MyTread(String name, int start, int end) {
        super(name);
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        long sum = 0;
        for (int i = start; i <= end; i++) {
            sum += i;
        }
        System.out.println(getName() + " finished: " + sum);
    }
}


