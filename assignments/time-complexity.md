# Time complexity quiz

Notes from a course quiz, not a judge problem. The snippets are pseudocode-style fragments, so they live here instead of in a `.java` file.

## 1. Two loops, one after the other

```java
int a = 0, b = 0;
for (i = 0; i < N; i++) {
    a = a + Math.random();
}
for (j = 0; j < M; j++) {
    b = b + Math.random();
}
```

**O(N + M) time, O(1) space.** The loops are separate, so their costs add instead of multiplying.

## 2. Inner loop that counts down to i

```java
int a = 0;
for (i = 0; i < N; i++) {
    for (j = N; j > i; j--) {
        a = a + i + j;
    }
}
```

**O(N^2).** The inner loop runs N - i times, so the total is N + (N - 1) + ... + 1 = N(N + 1)/2.

## 3. Linear outer loop, doubling inner loop

```java
int i, j, k = 0;
for (i = n / 2; i <= n; i++) {
    for (j = 2; j <= n; j = j * 2) {
        k = k + n / 2;
    }
}
```

**O(n log n).** The outer loop runs about n/2 times and the inner one about log2(n) times.

## 4. Halving a counter

```java
int a = 0, i = N;
while (i > 0) {
    a += i;
    i /= 2;
}
```

**O(log N).** i is halved every time, so it reaches 0 after about log2(N) steps.

## 5. Multiplying the counter by k

```java
for(int i=1;i<n;i++){
i*=k;
}
```

**O(log_k n), for k > 1.** Each pass multiplies i by k (and then adds 1), so i grows at least as fast as the powers of k. With k = 1 only the i++ is left and it is O(n).

## 6. Triangular nested loop

```java
int value = 0;
for(int i=0;i<n;i++)
    for(int j=0;j<i;j++)
    value += 1;
```

**value ends up as n(n - 1)/2, so O(n^2) time.** The inner loop runs i times, and 0 + 1 + ... + (n - 1) = n(n - 1)/2.
