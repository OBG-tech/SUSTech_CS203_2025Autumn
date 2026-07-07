# LAB2 Problems

---

# Problem A: Merge

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Merge
is an essiential step when you implement Merge Sort Algorithm. That is, given two sorted arrays, you need to combine them to one sorted array. Lanran gets puzzled at how to implement
Merge
operation, could you help him?

## Input

The first line contains an integer T(1 ≤ T ≤10), representing the number of test cases.
In each test case, the first line will be two integers n and m, which are the lengths of the two sorted arrays in the ascending order.
The second line will be the terms of the first array.
The third line will be the terms of the second array. (1 <= n, m <= 10
5
, the combat values will in the range of [0, 10
9
])

## Output

For each test case, print the combined array.

## Sample Input

```
1
4 5
1 2 3 4
1 2 3 4 5
```

## Sample Output

```
1 1 2 2 3 3 4 4 5
```

---

# Problem B: Double Median

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a sequence \(\{a_1, a_2, ..., a_n\}\) with \(n\) numbers.
Please output the
double
of the median of \(\{a\}\).
The definition of the median:
Assume \(m\) is the median of \(\{a\}\):
if \(n\) is odd, then \(2m = 2a_{\frac{n+1}{2}}\);
if \(n\) is even, then \(2m = a_\frac{n}2+a_{\frac{n}2 + 1}\)

## Input

The first line is an integer \(n\)
The second line will be \(n\) integers: \(a_1, a_2, ..., a_n\)
For all cases, \(1 \leq n \leq 5*10^6\), \(0 \leq a_i \leq 2147483647\)

## Output

Output one integer indicates the double of the median.

## Sample Input

```
6
3 2 1 4 5 6
```

## Sample Output

```
7
```

## Hint

In the sample case, the median is 3.5, so the answer is 3.5 * 2 = 7

---

# Problem C: Bubble Sort

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Vince is curious about how many swap times does
Bubble Sort
need to sort an array. He implements
Bubble Sort Algorithm
within 0.000001 second and gets the answer. Now, he wants to find a more efficient way to calculate.  Could you solve it?
In Bubble Sort algorithm, you can only swap
adjacent
elements.

## Input

The first line will be an integer T (1 ≤ T ≤10), which is the number of test cases.
For each test case, the first line will be an integer n (1 ≤ n ≤ 10
5
) showing the length of array. Then there are n integers. It is guarenteed that each number will not exceed the limit of int.

## Output

For each case, please output the swap times that
Bubble Sort
needs to sort the array.

## Sample Input

```
1
4
4 1 2 3
```

## Sample Output

```
3
```

---

# Problem D: Lucky number

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given \(n\) numbers \(a_1,a_2,...,a_n\), and an integer \(k\), Lanran thinks that the \(k^{th}\) smallest number is a lucky number. Please tell him what is the value of the lucky number.

## Input

The first line of the input contains two integers \(n, k(1\le n\le 1\ 000\ 000, 1\le k\le n)\).
The second line contains \(n\) integers \(a_{1},a_{2},...,a_{n}(0\le a_{i}\le 1\ 000\ 000)\).

## Output

Output one integer indicates the answer.

## Sample Input

```
5 3
1 4 2 6 8
```

## Sample Output

```
4
```

---

# Problem E: Arrange Seats in a Round Table

- **Time Limit:** 2 Sec
- **Memory Limit:** 128 MB

## Description

Suppose there are
n students in CS203 DSAA, the height of each student is \(a_i (1 \leq i \leq n)\). You
are asked to arrange these students to the seats (i.e., \(b_1, b_2, …, b_n\)) in a
round table such that the minimum value, denoted by \(k\), of the medium height of every
three students in consecutive seats (i.e., \(b_i\), \(b_{i\bmod n + 1}\),
\(b_{(i + 1)\bmod n + 1}\)
) is
maximized.
Please print
\(k\) and the
height of the student in seats \(b_1, b_2, …, b_n\)
.
If it has more than one possible solution,
print the height of the student in seats \(b_1, b_2, …, b_n\) with smallest lexicographical order.

## Input

There will be two lines.
The first line will be an integer \(n\).
The second line will be \(n\) integers \(a_1, a_2, ..., a_n\).
For all test cases, \(3\leq n\leq 10^6, 0\leq a_i\leq 10^9\).

## Output

There will be two lines.
The first line prints the value of k
The second line prints the height of the student in seats \(b_1, b_2, …, b_n\).

## Sample Input

```
6
6 5 4 3 2 1
```

## Sample Output

```
3
1 3 4 2 5 6
```

## Hint

You can find the definition of lexicographical
order at
https://en.wikipedia.org/wiki/Lexicographic_order

---

# Problem F: Plants vs. Zombies

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

You want your plants be more stronger to against the zombies. You have \(n\) plants, each plant has two attributes: height and strength. Crazy Dave has two kinds of fertilizer \(F_h\) and \(F_s\). Each bag of \(F_h\) can make one plant double its height, and each bag of \(F_s\) can make one plant's strength equals its height. Crazy Dave gives you p bags of \(F_h\) and q bags of \(F_s\). You want to maximize the sum of your plants' strength.
More formally, you are given n pair of integers \(<h_i, s_i>\), which indicates the height and strength of the i-th plant. You can use at most p times \(F_h\) and at most q times \(F_s\)
If you give a \(F_h\) to the i-th plant, then \(h_i = h_i * 2\);
If you give a \(F_s\) to the i-th plant, then \(s_i = h_i\).
You want to maximize the \(\sum s_i\)

## Input

The first line of the input contains three integers \(n,p,q\).
For the next \(n\) lines, each line contains two integers \(h_i, s_i\), indicates the height and strength of the i-th plant.
For all cases, \(1 ≤ n ≤ 2*10^5,~0 ≤ p ≤ 20,~0 ≤ q ≤ 2*10^5,~1\leq h_i,s_i \leq 10^9\).

## Output

Print one integer indicates the maximum of \(\sum s_i\).

## Sample Input

```
2 1 1
10 8
6 1
```

## Sample Output

```
21
```

---

