public class SequentialSum {

    public static void calculate() {

        long sum = 0;

        for (int i = 1; i <= 1_000_000; i++) {
            sum += i;
        }

        System.out.println("Sequential sum finished: " + sum);
    }
}
