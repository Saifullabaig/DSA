import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

/**
 * Problem: Closest Numbers (HackerRank:
 *          https://www.hackerrank.com/challenges/closest-numbers/problem)
 * Approach: After sorting, the closest pair must be adjacent. One pass finds the smallest adjacent
 *           difference and a second pass outputs every adjacent pair with that difference, in
 *           ascending order.
 * Time: O(n log n)  Space: O(n) for the output
 */
class Result {

    /*
     * Complete the 'closestNumbers' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts INTEGER_ARRAY arr as parameter.
     */

    public static List<Integer> closestNumbers(List<Integer> arr) {
    // Write your code here
        List<Integer> res = new ArrayList();
        Collections.sort(arr);//2345
        int n = arr.size();
        // Upper bound to start from; any adjacent difference of the sorted values is no larger
        int smallestDiff = arr.get(n-1);
        for(int i=1;i<n;i++){
            int diff = arr.get(i) - arr.get(i-1);
            if(diff < smallestDiff){
                smallestDiff = diff;
            }
        }
        for(int i=1;i<n;i++){
            if(arr.get(i) - arr.get(i-1) == smallestDiff){
                res.add(arr.get(i-1));
                res.add(arr.get(i));
            }
        }
        return res;

    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

        List<Integer> result = Result.closestNumbers(arr);

        bufferedWriter.write(
            result.stream()
                .map(Object::toString)
                .collect(joining(" "))
            + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
