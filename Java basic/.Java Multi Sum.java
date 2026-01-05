import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {
    public static void main(String args[] ) throws Exception {
        Arithmetic arithmetic = new Arithmetic();

        // Example Integer array
        Integer[] nums = {1, 2, 3, 4, 5};

        // Print result (required for stdout)
        System.out.println(arithmetic.sum(nums)); // Output: 15
    }

    // Make this static so main can access it
    static class Arithmetic {

        // Sum for Integer array
        public Integer sum(Integer[] ints) {
            int total = 0;
            for (Integer num : ints) {
                total += num;
            }
            return total;
        }

        // Sum for String array (concatenation)
        public String sum(String[] strings) {
            StringBuilder result = new StringBuilder();
            for (String s : strings) {
                result.append(s);
            }
            return result.toString();
        }
    }
}
