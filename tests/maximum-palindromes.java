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
 * Problem: Maximum Palindromes (HackerRank:
 *          https://www.hackerrank.com/challenges/maximum-palindromes/problem)
 * Approach: Prefix counts of each letter give the letter frequencies of s[l..r] in O(26). A longest
 *           palindrome uses every pair, so its left half is an arrangement of pairs_c = count_c / 2
 *           copies of each letter: (sum of pairs_c)! / product(pairs_c!) ways. If any letters have
 *           an odd count, each of them can sit in the middle, so multiply by how many there are.
 *           Factorials and inverse factorials mod 1e9+7 are computed once; the inverse of n! comes
 *           from Fermat's little theorem and the rest follow from 1/(i-1)! = i * 1/i!.
 * Time: O(26 * n) setup, O(26) per query  Space: O(26 * n)
 */
class Result {
    static final int MOD = 1_000_000_007;
    // prefix[i][c] = how many times letter c appears in the first i characters
    static int[][] prefix;
    static long[] fact;
    static long[] invFact;

    /*
     * Complete the 'initialize' function below.
     *
     * The function accepts STRING s as parameter.
     */

    public static void initialize(String s) {
        // This function is called once before all queries.
        int n = s.length();
        prefix = new int[n+1][26];
        for(int i=0;i<n;i++){
            for(int c=0;c<26;c++){
                prefix[i+1][c] = prefix[i][c];
            }
            prefix[i+1][s.charAt(i) - 'a']++;
        }

        fact = new long[n+1];
        invFact = new long[n+1];
        fact[0] = 1;
        for(int i=1;i<=n;i++){
            fact[i] = fact[i-1] * i % MOD;
        }
        invFact[n] = power(fact[n], MOD-2);
        for(int i=n;i>0;i--){
            invFact[i-1] = invFact[i] * i % MOD;
        }
    }

    private static long power(long base, int exp) {
        long res = 1;
        while(exp > 0){
            if((exp & 1) == 1) res = res * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return res;
    }

    /*
     * Complete the 'answerQuery' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER l
     *  2. INTEGER r
     */

    public static int answerQuery(int l, int r) {
        // Return the answer for this query modulo 1000000007.
        int pairs = 0;
        int odd = 0;
        long res = 1;
        for(int c=0;c<26;c++){
            // l and r are 1-based and inclusive
            int count = prefix[r][c] - prefix[l-1][c];
            pairs += count / 2;
            odd += count % 2;
            res = res * invFact[count / 2] % MOD;
        }
        res = res * fact[pairs] % MOD;
        if(odd > 0) res = res * odd % MOD;
        return (int) res;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        Result.initialize(s);

        int q = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, q).forEach(qItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int l = Integer.parseInt(firstMultipleInput[0]);

                int r = Integer.parseInt(firstMultipleInput[1]);

                int result = Result.answerQuery(l, r);

                bufferedWriter.write(String.valueOf(result));
                bufferedWriter.newLine();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
