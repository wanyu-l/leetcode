package Math;

import java.util.Comparator;
import java.util.PriorityQueue;

public class UglyNumbers {

    //  1201 Ugly Number III
    private static int nthUglyNumber(int n, int a, int b, int c) {
        PriorityQueue<Integer> numbers = new PriorityQueue<>(Comparator.reverseOrder());
        numbers.add(a);
        numbers.add(b);
        numbers.add(c);
        int big = numbers.poll();
        int med = numbers.poll();
        int small = numbers.poll();
        int max = small * n;
        int multiplesOfMed = max / med;
        int multiplesOfBig = max / big;
        for (int i = 1; i <= multiplesOfMed; i++) {
            if (i * med % small != 0) {
                numbers.add(i * med);
            }
        }
        for (int i = 1; i <= multiplesOfBig; i++) {
            if (i * big % small != 0 && i * big % med != 0) {
                numbers.add(i * big);
            }
        }
        if (!numbers.isEmpty()) {
            int val = max;
            int countSmall = n;
            for (int count = numbers.size(); count > 0; count--){
                if (val % small == 0) {
                   if (val - small < numbers.peek()) {
                       val = numbers.poll();
                   } else {
                       val -= small;
                       countSmall--;
                   }
                } else {
                    if ((countSmall - 1) * small < numbers.peek()) {
                        val = numbers.poll();
                    } else {
                        countSmall--;
                        val = countSmall * small;
                    }
                }
            }
            return val;
        }
        return max;
    }

    public static void main(String[] args) {

    }
}
