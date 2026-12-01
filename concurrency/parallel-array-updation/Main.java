import java.util.Vector;
// import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

class Adder {

    final double mili_factor = 1_000_000_000.0;
    final int n = 1_000_000_00;
    Vector<Integer> base_vec;

    Adder() {
        base_vec = new Vector<>(n);
        for (int i = 0; i < n; i++) {
            if ((i & 1) == 1) {
                base_vec.add(100);
            } else {
                base_vec.add(50);
            }
        }
    }

    public Vector<Integer> add_single_thread() {
        Vector<Integer> ans = new Vector<>(n);

        for (int i = 0; i < n; i++) {
            ans.add(0);
        }

        ans.set(0, base_vec.get(0));

        long start_time = System.nanoTime();
        for (int i = 1; i < n; i++) {
            ans.set(i, base_vec.get(i) + base_vec.get(i - 1));
        }

        long end_time = System.nanoTime();

        double time_taken = (end_time - start_time) / mili_factor;
        System.out.printf("Time taken by add_single_tread : %f sec", time_taken);
        System.out.println();

        return ans;
    }

    // multi thread function
    public Vector<Integer> add_multi_thread() {

        Vector<Integer> ans = new Vector<>(n);

        for (int i = 0; i < n; i++) {
            ans.add(0);
        }

        final int thread_count = 3;

        final int window_size = n / thread_count;

        int idx = 1;

        ans.set(0, base_vec.get(0));
        List<Thread> threads = new ArrayList<>();
        long start_time = System.nanoTime();

        while (idx < n) {
            final int cur_idx = idx;
            Thread thread = new Thread(() -> {
                int cur_window = window_size;
                int index = cur_idx;
                while (cur_window-- >= 0) {
                    if (index < n) {
                        ans.set(index, base_vec.get(index) + base_vec.get(index - 1));
                        cur_window--;
                        index++;
                    } else {
                        break;
                    }
                }

            });
            threads.add(thread);
            thread.start();
            idx += Math.min(window_size, n - idx);
        }

        System.out.println("Joining main to the threads");
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // multi thread end
        long end_time = System.nanoTime();
        double time_taken = (end_time - start_time) / mili_factor;
        System.out.printf("Time taken by add_mutli_thread : %f secs", time_taken);

        System.out.println();

        return ans;
    }

}

public class Main {
    public static void main(String[] args) {

        // final long mili_factor = 1_000_000;
        // long start_time = System.nanoTime();

        Adder adder = new Adder();

        Vector<Integer> ans_single_thread = adder.add_single_thread();

        System.out.println("Ans from single thread call");

        for (int i = 0; i < 20; i++) {
            System.out.printf("%d, ", ans_single_thread.get(i));
        }

        System.out.println();

        Vector<Integer> ans_multi_thread = adder.add_multi_thread();

        System.out.printf("Ans from single thread call");

        for (int i = 0; i < 20; i++) {
            System.out.printf("%d, ", ans_multi_thread.get(i));
        }

        // System.out.printf("Hi there, here we go. the num is %d", num);
        // System.out.println();
        // long end_time = System.nanoTime();
        // long time_taken = (end_time - start_time) / mili_factor;
        // System.out.printf("Time taken : %d", time_taken);
    }
}
