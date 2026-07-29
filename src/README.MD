# 🏆 Java Competitive Programming — Complete Beginner's Guide

> **"You don't have to be the fastest coder. You just have to be smarter than the problem."**
>
> Study this guide tonight. Crush your competition tomorrow. Let's go! 🚀

---

## 📚 Table of Contents

1. [Introduction](#1-introduction)
2. [Java Setup for Competitive Programming](#2-java-setup-for-competitive-programming)
3. [The Ultimate Java Template](#3-the-ultimate-java-template)
4. [Essential Java Concepts](#4-essential-java-concepts)
5. [Problem Solving Patterns](#5-problem-solving-patterns)
6. [Tips and Tricks](#6-tips-and-tricks)
7. [Common Beginner Confusions](#7-common-beginner-confusions)
8. [Mini Practice Problems](#8-mini-practice-problems)
9. [Contest Strategy for Tomorrow](#9-contest-strategy-for-tomorrow)
10. [Useful Learning Resources](#10-useful-learning-resources)

---

## 1. Introduction

### 🎮 What is Competitive Programming?

Imagine you're playing a video game. The game gives you a puzzle: *"I have 5 apples, and I eat 2 each day. How many days until I run out?"* You have **only 2 seconds** to solve it!

That's competitive programming. A website gives you a problem. You write code that solves it **correctly** and **quickly**. The program is tested on hidden inputs, and if it solves them all within the time limit — you score points!

It's like a **sport for coders**. Instead of running fast or jumping high, you think fast and code smart.

### ☕ Why Java?

Java is like a **trusty Swiss Army knife**:

- It's **fast enough** for most problems (don't believe the myths!)
- It has **huge built-in libraries** — sorting, data structures, math — all ready to use
- Most universities teach Java, so you likely already know it
- **Integer overflow protection** with `long` and `BigInteger` — a lifesaver!

> ⚠️ Java's only weakness: **input/output (I/O) can be slow** if used naively. We'll fix that in Section 2!

### 🧠 The Right Mindset

Think of yourself as a **detective**, not just a coder:

1. **CanteenLine carefully** — many problems trick you in the problem statement
2. **Don't panic** — every problem has a logical solution
3. **Start simple** — brute force first, optimize later
4. **Test your code mentally** before submitting
5. **Move on** if you're stuck — come back later with fresh eyes

> 💡 *"Competitive programming is 80% thinking, 20% typing."*

---

## 2. Java Setup for Competitive Programming

### 🐢 Why `Scanner` is Slow

Imagine a cashier who individually unwraps every item before scanning it. That's `Scanner`. It works, but it's **painfully slow** for large inputs.

In competitive programming, inputs can have **millions of numbers**. If your I/O is slow, you'll get **TLE (Time Limit Exceeded)** — even if your algorithm is correct!

```java
// ❌ SLOW - Don't use this for large inputs
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
```

### 🚀 Fast Input with `BufferedReader`

`BufferedReader` is like a cashier who grabs a whole **handful of items at once** and processes them together. Much faster!

```java
// ✅ FAST - Use this instead
import java.io.*;
import java.util.*;

BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
StringTokenizer st = new StringTokenizer(br.readLine());

int n = Integer.parseInt(st.nextToken());  // CanteenLine an integer
long x = Long.parseLong(st.nextToken());   // CanteenLine a long
```

### 🖨️ Fast Output with `PrintWriter`

`System.out.println()` flushes the output buffer after **every single line**. That's like mailing each letter separately instead of bundling them.

`PrintWriter` buffers everything and sends it all at once — much faster!

```java
// ✅ FAST output
PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
pw.println("Hello World");
pw.println(42);
pw.flush(); // IMPORTANT: Always flush at the end!
```

### 📊 Speed Comparison

| Method | Speed | Use When |
|--------|-------|----------|
| `Scanner` | 🐢 Slow | Small inputs, practice only |
| `BufferedReader` | 🚀 Fast | Always in contests! |
| `System.out.println` | 🐢 Slow | Avoid for many outputs |
| `PrintWriter` | 🚀 Fast | Always in contests! |

---

## 3. The Ultimate Java Template

Copy this template at the start of **every contest**. It's your launchpad! 🛸

```java
import java.io.*;
import java.util.*;

public class Main {

    // ── Fast I/O ──────────────────────────────────────────────────────────────
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    // CanteenLine a full line
    static String nextLine() throws IOException {
        return br.readLine();
    }

    // CanteenLine next token (word/number) from current line
    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    // CanteenLine next integer
    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    // CanteenLine next long (for big numbers!)
    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    // CanteenLine next double
    static double nextDouble() throws IOException {
        return Double.parseDouble(next());
    }

    // ── Main Solution ─────────────────────────────────────────────────────────
    public static void main(String[] args) throws IOException {

        int T = nextInt(); // Number of test cases (remove if not needed)

        while (T-- > 0) {
            solve();
        }

        pw.flush(); // NEVER forget this!
    }

    // Put your solution logic here
    static void solve() throws IOException {
        int n = nextInt();
        // ... your code here
        pw.println(n);
    }
}
```

### 🔍 What Every Part Does

| Part | Purpose |
|------|---------|
| `BufferedReader br` | Fast input reader — reads chunks of text |
| `PrintWriter pw` | Fast output writer — batches all output |
| `StringTokenizer st` | Splits a line into individual tokens (words/numbers) |
| `next()` | Gets the next word or number as a String |
| `nextInt()` | Gets the next number as an integer |
| `nextLong()` | Gets the next number as a long (for big numbers!) |
| `int T = nextInt()` | Number of test cases (many problems have multiple) |
| `while (T-- > 0)` | Loops through each test case |
| `pw.flush()` | Sends all buffered output — MUST be at the end! |

> 💡 **Pro tip:** Always put your logic inside `solve()`. This keeps `main` clean and handles multiple test cases automatically.

---

## 4. Essential Java Concepts

### 📦 4.1 Arrays

**What is it?** An array is like a **row of lockers**. Each locker has a number (index, starting from 0), and you can put one thing inside each locker.

```java
// Declare an array of 5 integers
int[] arr = new int[5];

// Set values
arr[0] = 10;
arr[1] = 20;
arr[2] = 30;

// Declare and initialize at once
int[] scores = {5, 3, 8, 1, 9};

// Access elements
System.out.println(scores[0]); // 5
System.out.println(scores[4]); // 9

// Get length
System.out.println(scores.length); // 5
```

**When you'll see this:** Almost every problem! Arrays store your input data.

---

### 🔁 4.2 Loops

**What is it?** Loops are like telling your friend: *"Eat one candy, eat one candy, eat one candy... until the bag is empty."*

```java
int[] arr = {1, 2, 3, 4, 5};

// For loop — classic
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}

// Enhanced for loop — cleaner
for (int x : arr) {
    System.out.println(x);
}

// While loop
int i = 0;
while (i < 5) {
    System.out.println(i);
    i++;
}
```

**When you'll see this:** Every single problem. Loops process arrays, count things, search for answers.

---

### 🤔 4.3 Conditions

**What is it?** Conditions are like a **bouncer at a club**: *"You must be taller than 150cm to enter."*

```java
int age = 17;

if (age >= 18) {
    System.out.println("You can vote!");
} else if (age >= 16) {
    System.out.println("Almost there!");
} else {
    System.out.println("Too young!");
}

// Ternary operator (shortcut)
String msg = (age >= 18) ? "Adult" : "Minor";
```

**When you'll see this:** Comparing values, checking if a number is odd/even, boundaries.

---

### 🔧 4.4 Functions (Methods)

**What is it?** A function is a **recipe**. Instead of writing the same steps 10 times, you write a recipe once and call it whenever you need it.

```java
// A function that checks if a number is even
static boolean isEven(int n) {
    return n % 2 == 0;
}

// A function that finds the maximum of two numbers
static int max(int a, int b) {
    return (a > b) ? a : b;
}

// Using the functions
System.out.println(isEven(4));    // true
System.out.println(max(10, 7));   // 10
```

**When you'll see this:** Anytime you repeat logic — primality checks, GCD, binary search.

---

### 🔤 4.5 String Manipulation

**What is it?** Strings are just **text**. Manipulating strings means cutting, joining, checking, and transforming text.

```java
String s = "hello world";

// Length
System.out.println(s.length());        // 11

// Access a character
System.out.println(s.charAt(0));       // 'h'

// Substring
System.out.println(s.substring(0, 5)); // "hello"

// Check if contains
System.out.println(s.contains("world")); // true

// Convert to array of characters
char[] chars = s.toCharArray();

// Convert to uppercase
System.out.println(s.toUpperCase());   // "HELLO WORLD"

// Split by space
String[] words = s.split(" ");
System.out.println(words[0]);          // "hello"

// String to int
int num = Integer.parseInt("42");

// int to String
String str = Integer.toString(42);
// or
String str2 = String.valueOf(42);
```

**When you'll see this:** Palindrome checks, anagram problems, parsing input.

---

### 🗂️ 4.6 Sorting

**What is it?** Sorting is putting things in order — like arranging books from shortest to tallest.

```java
int[] arr = {5, 2, 8, 1, 9, 3};

// Sort ascending (smallest to largest)
Arrays.sort(arr);
System.out.println(Arrays.toString(arr)); // [1, 2, 3, 5, 8, 9]

// Sort a portion: sort from index 1 to 3 (exclusive)
Arrays.sort(arr, 1, 4);

// Sort descending (you need Integer[] not int[])
Integer[] arr2 = {5, 2, 8, 1, 9};
Arrays.sort(arr2, Collections.reverseOrder());
System.out.println(Arrays.toString(arr2)); // [9, 8, 5, 2, 1]

// Sort strings
String[] words = {"banana", "apple", "cherry"};
Arrays.sort(words);
System.out.println(Arrays.toString(words)); // [apple, banana, cherry]
```

**When you'll see this:** Finding the median, minimum/maximum problems, meeting prerequisites.

---

### 📋 4.7 ArrayList

**What is it?** An `ArrayList` is like an **elastic waistband pants** — it grows and shrinks as needed! Unlike arrays, you don't need to know the size upfront.

```java
import java.util.*;

ArrayList<Integer> list = new ArrayList<>();

// Add elements
list.add(10);
list.add(20);
list.add(30);

// Access element
System.out.println(list.get(0)); // 10

// Size
System.out.println(list.size()); // 3

// Remove by index
list.remove(1); // removes 20

// Check if contains
System.out.println(list.contains(10)); // true

// Sort
Collections.sort(list);

// Loop through
for (int x : list) {
    System.out.println(x);
}
```

**When you'll see this:** When you don't know how many elements you'll collect, dynamic results.

---

### 🗺️ 4.8 HashMap

**What is it?** A `HashMap` is like a **dictionary**. You look up a word (key), and it gives you the definition (value). Blazing fast — O(1) lookup!

```java
import java.util.*;

HashMap<String, Integer> map = new HashMap<>();

// Add key-value pairs
map.put("apple", 5);
map.put("banana", 3);
map.put("cherry", 8);

// Get value by key
System.out.println(map.get("apple")); // 5

// Check if key exists
System.out.println(map.containsKey("banana")); // true

// Get value or default (avoids null errors)
System.out.println(map.getOrDefault("grape", 0)); // 0

// Update value
map.put("apple", map.get("apple") + 1); // apple = 6

// Frequency counting shortcut
map.put("apple", map.getOrDefault("apple", 0) + 1);

// Loop through
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

**When you'll see this:** Counting frequencies, checking for duplicates, grouping.

---

### ➕ 4.9 Basic Math Operations

```java
// Modulo (remainder after division) — super useful!
System.out.println(10 % 3);  // 1
System.out.println(7 % 2);   // 1 (odd check: n % 2 == 1)

// Integer division (floors automatically)
System.out.println(7 / 2);   // 3 (not 3.5!)

// Absolute value
System.out.println(Math.abs(-5));  // 5

// Maximum and minimum
System.out.println(Math.max(10, 3)); // 10
System.out.println(Math.min(10, 3)); // 3

// Power: 2^10
System.out.println((long) Math.pow(2, 10)); // 1024

// Square root
System.out.println(Math.sqrt(16)); // 4.0

// GCD (Greatest Common Divisor) — write your own!
static long gcd(long a, long b) {
    return b == 0 ? a : gcd(b, a % b);
}

// LCM (Least Common Multiple)
static long lcm(long a, long b) {
    return a / gcd(a, b) * b;
}

// Check if prime
static boolean isPrime(int n) {
    if (n < 2) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}
```

**When you'll see this:** Almost every problem involves some math — remainders, primes, GCD.

---

## 5. Problem Solving Patterns

### 🔍 5.1 Linear Search

**What is it?** Check every element one by one until you find what you need. Like looking for your keys by checking every pocket.

**Example Problem:** *Given an array of N numbers, find if the number X exists in it.*

```java
static void solve() throws IOException {
    int n = nextInt();
    int x = nextInt();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) arr[i] = nextInt();

    boolean found = false;
    for (int i = 0; i < n; i++) {
        if (arr[i] == x) {
            found = true;
            break; // Stop as soon as we find it
        }
    }
    pw.println(found ? "YES" : "NO");
}
```

**Step-by-step:**
1. CanteenLine the array
2. Loop through each element
3. If element equals X, mark found and break
4. Print result

**Time Complexity:** O(N) — checks each element once.

---

### ➕ 5.2 Prefix Sums

**What is it?** Precompute running totals so you can answer **range sum queries instantly** instead of re-adding every time.

Imagine a highway with toll booths at every km. Instead of counting tolls between km 3 and km 7 every time, you pre-add them once and just subtract!

**Example Problem:** *Given array A of N numbers, answer Q queries: "What is the sum of elements from index L to R?"*

```java
static void solve() throws IOException {
    int n = nextInt();
    int[] a = new int[n + 1];
    long[] prefix = new long[n + 1];

    for (int i = 1; i <= n; i++) {
        a[i] = nextInt();
        prefix[i] = prefix[i - 1] + a[i]; // Build prefix sum
    }

    int q = nextInt();
    while (q-- > 0) {
        int l = nextInt();
        int r = nextInt();
        // Sum from l to r = prefix[r] - prefix[l-1]
        pw.println(prefix[r] - prefix[l - 1]);
    }
}
```

**Step-by-step:**
1. Build prefix array: `prefix[i] = prefix[i-1] + a[i]`
2. For query [L, R]: answer is `prefix[R] - prefix[L-1]`
3. This turns each query from O(N) to O(1)!

**Before prefix sum:** Q queries × N elements = O(N×Q) — might be 10^10, too slow!  
**After prefix sum:** Build O(N) + Q queries × O(1) = O(N+Q) — lightning fast! ⚡

---

### 👉👈 5.3 Two Pointers

**What is it?** Use two variables (pointers) that move through an array from different directions. Like two people walking toward each other to find a meeting point.

**Example Problem:** *Given a sorted array, find two numbers that add up to target T.*

```java
static void solve() throws IOException {
    int n = nextInt();
    int target = nextInt();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) arr[i] = nextInt();

    Arrays.sort(arr); // Must be sorted!

    int left = 0, right = n - 1;
    boolean found = false;

    while (left < right) {
        int sum = arr[left] + arr[right];
        if (sum == target) {
            found = true;
            break;
        } else if (sum < target) {
            left++;  // Need bigger sum, move left pointer right
        } else {
            right--; // Need smaller sum, move right pointer left
        }
    }

    pw.println(found ? "YES" : "NO");
}
```

**Step-by-step:**
1. Sort the array
2. Start left pointer at beginning, right at end
3. If sum == target → found!
4. If sum < target → move left pointer right (make sum bigger)
5. If sum > target → move right pointer left (make sum smaller)

**Time Complexity:** O(N log N) for sort + O(N) for two pointers = O(N log N)

---

### 📊 5.4 Frequency Counting

**What is it?** Count how many times each value appears. Like tallying votes in an election.

**Example Problem:** *Given N numbers, find the one that appears most frequently.*

```java
static void solve() throws IOException {
    int n = nextInt();
    HashMap<Integer, Integer> freq = new HashMap<>();

    for (int i = 0; i < n; i++) {
        int x = nextInt();
        freq.put(x, freq.getOrDefault(x, 0) + 1);
    }

    int maxVal = -1, maxFreq = 0;
    for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
        if (entry.getValue() > maxFreq) {
            maxFreq = entry.getValue();
            maxVal = entry.getKey();
        }
    }

    pw.println(maxVal);
}
```

**For small ranges (0 to 1000), use an array instead — it's faster:**

```java
int[] count = new int[1001]; // count[i] = how many times i appeared
for (int i = 0; i < n; i++) {
    count[nextInt()]++;
}
```

---

### 🗃️ 5.5 Sorting + Logic

**What is it?** Many problems become trivial once the data is sorted. Sort first, then apply simple logic.

**Example Problem:** *You have N jobs. Each job takes `time[i]` minutes. You want to finish as many jobs as possible within T total minutes. What's the maximum number of jobs?*

```java
static void solve() throws IOException {
    int n = nextInt();
    int T = nextInt();
    int[] time = new int[n];
    for (int i = 0; i < n; i++) time[i] = nextInt();

    Arrays.sort(time); // Sort shortest to longest

    int count = 0, total = 0;
    for (int i = 0; i < n; i++) {
        if (total + time[i] <= T) {
            total += time[i];
            count++;
        } else {
            break; // No point checking longer jobs
        }
    }

    pw.println(count);
}
```

**Why it works:** Greedily pick the shortest jobs first. This always maximizes the count.

---

### 💡 5.6 Greedy Thinking

**What is it?** Always make the **locally best choice** at each step. Like always picking the most ripe fruit first before it goes bad.

> ⚠️ Greedy doesn't always work! You must prove or intuitively verify that local best = global best.

**Example Problem:** *You have coins of value 1, 5, 10, 25. Make change for N cents using the fewest coins.*

```java
static void solve() throws IOException {
    int n = nextInt();
    int[] coins = {25, 10, 5, 1}; // Largest first!
    int count = 0;

    for (int coin : coins) {
        count += n / coin; // Use as many of this coin as possible
        n %= coin;         // Remaining amount
    }

    pw.println(count);
}
```

---

### 🔄 5.7 Basic Recursion

**What is it?** A function that **calls itself** to solve smaller versions of the same problem. Like looking in a mirror that reflects another mirror.

**Example: Factorial**  
`5! = 5 × 4! = 5 × 4 × 3! = 5 × 4 × 3 × 2 × 1 = 120`

```java
static long factorial(int n) {
    if (n == 0) return 1;         // Base case — stop here!
    return n * factorial(n - 1);  // Recursive case
}
```

**Example: Fibonacci**

```java
static long fib(int n) {
    if (n <= 1) return n; // Base cases: fib(0)=0, fib(1)=1
    return fib(n - 1) + fib(n - 2);
}
// ⚠️ This is slow for large n! Use memoization below.
```

**Fibonacci with Memoization (caching results):**

```java
static long[] memo = new long[100];
static Arrays.fill(memo, -1);

static long fib(int n) {
    if (n <= 1) return n;
    if (memo[n] != -1) return memo[n]; // Already computed!
    return memo[n] = fib(n - 1) + fib(n - 2);
}
```

> 💡 **Rule of Recursion:** Always have a **base case** (when to stop), otherwise you get infinite recursion = stack overflow!

---

## 6. Tips and Tricks

### ⚡ Speed Tips

#### Always Use Fast I/O
```java
// Use the template from Section 3 — always!
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
```

#### Use StringBuilder for String Concatenation
```java
// ❌ SLOW — creates new String object every time
String s = "";
for (int i = 0; i < 100000; i++) s += "a";

// ✅ FAST — builds in a buffer
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 100000; i++) sb.append("a");
String s = sb.toString();
```

---

### 🔢 Use `long` Instead of `int` When Needed

`int` can hold up to ~2.1 billion (2 × 10⁹). If the answer could be bigger, use `long` (up to ~9.2 × 10¹⁸)!

```java
// ❌ Overflow! 200000 * 200000 = 40,000,000,000 > int max
int result = 200000 * 200000; // Wrong answer!

// ✅ Correct
long result = 200000L * 200000L; // Note the L suffix!
// or
long result = (long) 200000 * 200000;
```

**Rule of thumb:** If N can be up to 10⁵ and you multiply two N-sized things, use `long`.

---

### 🧮 Math Tricks

```java
// Check if n is even/odd (faster than n % 2 == 0)
boolean isEven = (n & 1) == 0;

// Multiply by 2 (bit shift)
int doubled = n << 1;

// Integer ceiling division (without Math.ceil)
int ceil = (a + b - 1) / b; // ceil(a/b)

// Modular arithmetic (keep numbers from overflowing)
final int MOD = 1_000_000_007;
long answer = (a * b) % MOD;

// Sum of 1 to N
long sum = (long) n * (n + 1) / 2;
```

---

### 🧹 Sorting Tricks

```java
// Sort 2D array by first column
int[][] arr = {{3,1}, {1,2}, {2,3}};
Arrays.sort(arr, (a, b) -> a[0] - b[0]);

// Sort by second column descending
Arrays.sort(arr, (a, b) -> b[1] - a[1]);

// Sort ArrayList of pairs by first, then second
ArrayList<int[]> list = new ArrayList<>();
list.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
```

---

### 🐛 Debugging During Contests

```java
// Use stderr for debug output — it won't affect your answer!
System.err.println("DEBUG: value of x = " + x);
System.err.println("DEBUG: array = " + Arrays.toString(arr));

// Quick array print
System.err.println(Arrays.toString(arr));

// Quick 2D array print
for (int[] row : grid) System.err.println(Arrays.toString(row));
```

> 💡 **Most online judges ignore stderr**, so your debug output won't accidentally appear in your answer!

---

## 7. Common Beginner Confusions

### 🚫 7.1 Off-By-One Errors

This is the #1 beginner mistake. Arrays in Java start at index **0**, not 1!

```java
int[] arr = {10, 20, 30, 40, 50};
//            0   1   2   3   4

// ❌ Wrong — ArrayIndexOutOfBoundsException!
for (int i = 0; i <= arr.length; i++) System.out.println(arr[i]);

// ✅ Correct — i < arr.length (not <=)
for (int i = 0; i < arr.length; i++) System.out.println(arr[i]);
```

**Also watch for:** `substring(0, n)` returns characters at index 0 to n-1, not n!

---

### ♾️ 7.2 Infinite Loops

Your loop must **always make progress** toward its exit condition.

```java
// ❌ Infinite loop — i never changes!
int i = 0;
while (i < 10) {
    System.out.println(i);
    // Forgot i++; !!!
}

// ❌ Infinite loop — wrong condition
for (int i = 10; i > 0; i++) { // i is increasing, never reaches 0!
    System.out.println(i);
}

// ✅ Correct
for (int i = 10; i > 0; i--) {
    System.out.println(i);
}
```

---

### 📥 7.3 Wrong Input Reading

```java
// Common mistake: mixing nextLine() with nextInt()
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
String s = sc.nextLine(); // ❌ This reads the leftover newline, not the next line!

// Fix: add an extra nextLine() to consume the newline
int n = sc.nextInt();
sc.nextLine(); // consume newline
String s = sc.nextLine(); // ✅ Now reads correctly
```

**With BufferedReader (recommended):**
```java
int n = nextInt();
String s = nextLine(); // ✅ Works correctly with our template
```

---

### 💥 7.4 Integer Overflow

```java
// Problem: n = 1,000,000,000 (10^9)
// n * n = 10^18, but int max is ~2.1 × 10^9
int n = 1_000_000_000;
int result = n * n; // ❌ OVERFLOW! Gives wrong negative number

long result = (long) n * n; // ✅ Correct: 10^18 fits in long
```

**Golden rule:** If numbers get large, **cast to long early**:
```java
long result = (long) a * b; // Cast before multiplying!
```

---

### 📦 7.5 Wrong Data Structure

| Situation | Use This |
|-----------|----------|
| Fixed number of elements | `int[]` array |
| Unknown number of elements | `ArrayList<Integer>` |
| Count frequencies | `HashMap<Integer, Integer>` or `int[]` |
| Need unique elements | `HashSet<Integer>` |
| Need elements in sorted order | `TreeSet<Integer>` |
| CanteenLine (first-in, first-out) | `ArrayDeque<>` |
| Stack (last-in, first-out) | `ArrayDeque<>` (use push/pop) |
| Priority (min/max heap) | `PriorityQueue<>` |

```java
// HashSet — automatically removes duplicates
HashSet<Integer> set = new HashSet<>();
set.add(1); set.add(2); set.add(2); // Only stores {1, 2}

// PriorityQueue — min-heap (smallest element first)
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.add(5); pq.add(1); pq.add(3);
System.out.println(pq.poll()); // 1 (smallest!)

// Max-heap (largest element first)
PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
```

---

## 8. Mini Practice Problems

### 🟢 Problem 1: Sum of Array

**Description:** Given N integers, print their sum.

**Input:**
```
5
1 2 3 4 5
```
**Output:**
```
15
```

**Solution:**
```java
static void solve() throws IOException {
    int n = nextInt();
    long sum = 0;
    for (int i = 0; i < n; i++) {
        sum += nextInt();
    }
    pw.println(sum);
}
```

**Explanation:** CanteenLine each number, keep a running total. Use `long` in case the sum is large!

---

### 🟢 Problem 2: Count Even Numbers

**Description:** Given N integers, count how many are even.

**Input:**
```
6
1 2 4 7 8 9
```
**Output:**
```
3
```

**Solution:**
```java
static void solve() throws IOException {
    int n = nextInt();
    int count = 0;
    for (int i = 0; i < n; i++) {
        int x = nextInt();
        if (x % 2 == 0) count++;
    }
    pw.println(count);
}
```

**Explanation:** For each number, check if divisible by 2 (even). Count how many pass the test.

---

### 🟡 Problem 3: Find the Maximum

**Description:** Given N integers, find the largest one.

**Input:**
```
5
3 7 1 9 2
```
**Output:**
```
9
```

**Solution:**
```java
static void solve() throws IOException {
    int n = nextInt();
    int maxVal = Integer.MIN_VALUE; // Start with smallest possible int
    for (int i = 0; i < n; i++) {
        int x = nextInt();
        maxVal = Math.max(maxVal, x);
    }
    pw.println(maxVal);
}
```

**Explanation:** Start with the smallest possible value. Replace it whenever we find something bigger. At the end, we have the maximum.

---

### 🟡 Problem 4: Two Sum (Sorted)

**Description:** Given a sorted array of N numbers and a target T, determine if any two numbers sum to T.

**Input:**
```
5 9
1 3 5 7 8
```
**Output:**
```
YES
```
*(because 1+8=9)*

**Solution:**
```java
static void solve() throws IOException {
    int n = nextInt();
    int target = nextInt();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) arr[i] = nextInt();

    int left = 0, right = n - 1;
    boolean found = false;

    while (left < right) {
        int sum = arr[left] + arr[right];
        if (sum == target) { found = true; break; }
        else if (sum < target) left++;
        else right--;
    }

    pw.println(found ? "YES" : "NO");
}
```

**Explanation:** Two pointer technique on a sorted array. Move pointers toward each other based on whether current sum is too small or too large.

---

### 🟠 Problem 5: Subarray Sum Query

**Description:** Given N numbers and Q queries, each query asks for the sum of elements from index L to R (1-indexed).

**Input:**
```
5
1 2 3 4 5
3
1 3
2 4
1 5
```
**Output:**
```
6
9
15
```

**Solution:**
```java
static void solve() throws IOException {
    int n = nextInt();
    long[] prefix = new long[n + 1];
    for (int i = 1; i <= n; i++) {
        prefix[i] = prefix[i - 1] + nextInt();
    }

    int q = nextInt();
    while (q-- > 0) {
        int l = nextInt();
        int r = nextInt();
        pw.println(prefix[r] - prefix[l - 1]);
    }
}
```

**Explanation:** Build prefix sums once. Each query is answered in O(1) using `prefix[r] - prefix[l-1]`. Without this, each query would scan the whole subarray — too slow for large input!

---

## 9. Contest Strategy for Tomorrow

### 📖 Reading Problems Efficiently

1. **CanteenLine the title** — gives a hint about the topic
2. **CanteenLine constraints first** — N ≤ 10⁵? 10⁹? This tells you what algorithm to use
3. **CanteenLine input/output format carefully** — understand exactly what's given and what's needed
4. **CanteenLine examples** — manually trace through them to understand the problem
5. **Re-read if confused** — don't code until you understand the problem completely!

### 📊 Constraints → Algorithm Guide

| Constraint | Likely Algorithm | Max Operations |
|-----------|-----------------|----------------|
| N ≤ 10 | Brute force, recursion | Any |
| N ≤ 20 | Bitmask DP | ~10⁶ |
| N ≤ 100 | O(N³) OK | ~10⁶ |
| N ≤ 1,000 | O(N²) OK | ~10⁶ |
| N ≤ 100,000 | O(N log N) needed | ~1.7×10⁶ |
| N ≤ 1,000,000 | O(N) needed | ~10⁶ |
| N ≤ 10¹⁸ | O(log N), math formula | ~60 |

### 🎯 Which Problem to Solve First

1. **Skim all problems first** (spend ~1-2 min each)
2. **Start with the easiest** — get easy points on the board first
3. **Don't get stuck** — if you've spent 20 min on one problem with no progress, move on
4. **Return to hard problems** after finishing easy ones with fresh eyes

### ⏰ Time Management

| Phase | Time |
|-------|------|
| CanteenLine all problems | 10-15 min |
| Solve easy problems | 30-60 min |
| Attempt medium problems | 60-90 min |
| Review/debug | Last 20 min |

> 💡 **Reserve 10-15 minutes at the end for reviewing output format** — many WAs come from printing wrong format (extra spaces, wrong newlines, etc.)

### 🐛 Debugging Strategy

1. **Check your algorithm first** — is the logic actually correct?
2. **Trace through examples manually** with pen and paper
3. **Check edge cases:** n=0, n=1, all same values, negative numbers, very large numbers
4. **Check data types:** Should this be `long`? Am I overflowing?
5. **Check off-by-one:** Is my loop `< n` or `<= n`? Do I start from 0 or 1?
6. **Use debug prints** (stderr) to see intermediate values
7. **Re-read the problem** — maybe you misunderstood something

---

## 10. Useful Learning Resources

### 📚 Documentation

| Resource | Link | What's Inside |
|----------|------|---------------|
| Java 17 Official Docs | https://docs.oracle.com/en/java/javase/17/docs/api/ | Complete Java API reference |
| CP-Algorithms | https://cp-algorithms.com/ | Algorithms explained with code |
| GeeksforGeeks DSA | https://www.geeksforgeeks.org/data-structures/ | Every data structure with Java examples |
| Java Cheat Sheet | https://introcs.cs.princeton.edu/java/11cheatsheet/ | Quick reference card |

---

### 🏆 Competitive Programming Platforms

| Platform | Link | Best For |
|----------|------|---------|
| **Codeforces** | https://codeforces.com/ | Best for beginners to advanced; Div. 4 & 3 are great for beginners |
| **AtCoder** | https://atcoder.jp/ | Clean problems, great beginner contests (ABC series) |
| **LeetCode** | https://leetcode.com/ | Interview prep; good for learning patterns |
| **HackerRank** | https://www.hackerrank.com/ | Beginner-friendly; has Java track |
| **GeeksforGeeks** | https://practice.geeksforgeeks.org/ | Practice with explanations |
| **CSES Problem Set** | https://cses.fi/problemset/ | Essential problems every competitive programmer should solve |

> 💡 **Start here for tomorrow:** Codeforces **Div. 4** or **Div. 3** problems. Filter by rating 800-1200 for beginner problems.

---

### 📺 YouTube Tutorials

#### 🎬 Competitive Programming Foundations

| Video | Channel | Link | What You'll Learn |
|-------|---------|------|-------------------|
| Competitive Programming - How to start | William Lin | https://www.youtube.com/watch?v=bVKHRtafgPc | How to begin CP, what to study, mindset |
| How to get good at Competitive Programming | Errichto | https://www.youtube.com/watch?v=xAeiXy8-9Y8 | Long-term improvement strategies, practice methods |
| Competitive Programming for Beginners | freeCodeCamp | https://www.youtube.com/watch?v=1qw5ITr3k9E | Full beginner course, 5 hours of content |

#### 🎬 Java for Competitive Programming

| Video | Channel | Link | What You'll Learn |
|-------|---------|------|-------------------|
| Java Input/Output for Competitive Programming | Rachit Jain | https://www.youtube.com/watch?v=3dMsHRa3ucY | Fast I/O, BufferedReader, optimizations |
| Competitive Programming in Java | CodeNCode | https://www.youtube.com/results?search_query=codencode+java+competitive+programming | Full Java CP series |

#### 🎬 Problem Solving Patterns

| Video | Channel | Link | What You'll Learn |
|-------|---------|------|-------------------|
| Two Pointers Technique | NeetCode | https://www.youtube.com/watch?v=QJNwK2uJyGs | Two pointers explained visually |
| Prefix Sum Algorithm | Abdul Bari | https://www.youtube.com/results?search_query=abdul+bari+prefix+sum | Prefix sum from scratch |
| Sliding Window Technique | NeetCode | https://www.youtube.com/watch?v=jM2dhDPYMQM | Fixed and variable sliding window |
| Sorting Algorithms Visualized | Abdul Bari | https://www.youtube.com/watch?v=pkkFqlG0Hds | See how sorting works visually |
| Greedy Algorithms | Abdul Bari | https://www.youtube.com/watch?v=ARvQcqJ_-NY | Greedy approach, when to use it |
| Recursion Basics | Abdul Bari | https://www.youtube.com/watch?v=kepBmgvWNDw | Recursion explained simply |

#### 🎬 Contest Walkthroughs

| Video | Channel | Link | What You'll Learn |
|-------|---------|------|-------------------|
| Codeforces Round Walkthrough | Errichto | https://www.youtube.com/c/Errichto/videos | Live contest strategy, thought process |
| LeetCode Weekly Contest | NeetCode | https://www.youtube.com/@NeetCodeIO/videos | Problem-solving approach live |

---

## 🎯 Quick Review Checklist for Tomorrow

Before the contest, make sure you can:

- [ ] Set up the Java template with fast I/O
- [ ] CanteenLine integers, longs, and strings correctly
- [ ] Sort arrays and ArrayLists
- [ ] Use HashMap for frequency counting
- [ ] Implement prefix sums
- [ ] Do two pointer technique
- [ ] Identify when to use `long` vs `int`
- [ ] Debug with `System.err.println`
- [ ] Handle multiple test cases

---

## 💪 Final Words of Encouragement

You've got this! Remember:

> **"Every expert was once a beginner."**

Tomorrow, when you sit down for the contest:

1. Take a deep breath 🧘
2. CanteenLine every problem before starting 📖
3. Start with the easiest 🟢
4. Write clean, simple code first ✍️
5. Test with the given examples ✅
6. Don't panic if you get WA — debug calmly 🐛
7. Enjoy the process! 🎮

Competitive programming is a skill that grows over time. Every contest, win or lose, makes you better. Today you're studying. Tomorrow you compete. Next month? You'll be helping others learn!

**Good luck! Go crush it! 🏆**

---

*Made with ❤️ for future competitive programmers. Study hard, code smart, think clearly.*