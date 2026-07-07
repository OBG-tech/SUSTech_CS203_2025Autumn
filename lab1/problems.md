# LAB1 Problems

---

# Problem A: Sum

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given \(n\), please calculate \(S(n)\) where
\[
S(n)=\sum_{i=1}^n i*(i+1)/2
\]

## Input

The 1st line is a positive integer \(T(1⩽ T ⩽ 100000)\)
which is the number of test cases.
Then \(T\) lines follow. Each line
has
an integer \(n(1⩽ n ⩽ 1000000)\) for a test case.

## Output

Output
T
lines. Each line is the result value
ans
.

## Sample Input

```
2
1
2
```

## Sample Output

```
1
4
```

---

# Problem B: Binary Search

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a nondecreasing sequence \(a\) with length \(n\). We want to know whether integer \(x\) in the array \(a\) or not.

## Input

The 1st line is a positive integer \(n(1⩽ n ⩽ 100000)\)
The 2nd line contains \(n\) integers: \(a_1, a_2, ... a_n\). For each \(a_i (0⩽ a_i ⩽ 10^9)\)
The 3rd line is a positive integer \(T(1⩽ T ⩽ 100000)\) which is the number of test case.
Then \(T\) lines follow. Each contains an integer \(x(1⩽ x ⩽ 10^9)\) for a test case.

## Output

For each test case, print "YES" (in a single line, without quotes) if \(x\) is in \(a\), otherwise print "NO".

## Sample Input

```
4
1 2 3 999999
2
99 
3
```

## Sample Output

```
NO
YES
```

---

# Problem C: Simple Problem

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a non-decreasing array \(A\), containing \(N\) positive integers \(a_1, a_2, ..., a_n\). There are \(Q\) queries. Each query gives \(x,y\), you are asked to check how many integers in \(A\) which are satisfying \(x < a_i < y\).

## Input

The first line of the input contains two integers \(N\) and \(Q\) \((1\le N\le 10^5, 1\le Q\le 10^5)--\) the length of \(A\) and the number of query.
The second line contains \(N\) integers \(a_i (1 \le a_i \le 10^9)\).
The \(i\)-th of the next \(Q\) lines contains two integers \(x_i, y_i (1 \le x \le y \le 10^9)\).

## Output

For each query, print "NO" (without quote) if none of integers in \(A\) satisfied the condition.
Otherwise, print "YES"(without quote) and the number of satisfied integers.

## Sample Input

```
5 3
1 2 3 4 5
3 5
1 6
5 5
```

## Sample Output

```
YES 1
YES 4
NO
```

---

# Problem D: Counting Triples

- **Time Limit:** 2 Sec
- **Memory Limit:** 128 MB

## Description

There is an array \(a_1, a_2, ..., a_n\). Do you know how many triples \((i,j,k)\) are there, which satisfy that \(i<j<k\) and \(a_i+a_j+a_k=S\) ?

## Input

The first line contains two integers \(n (1\leq n\leq 3*10^3), S (1\leq S\leq 10^9)\), indicating the length of the array and the sum of three elements for each triple.
The second line contains \(n\) integers \(a_1, a_2, ... a_n (1\leq a_i\leq 10^9)\), indicating the array. It's guaranteed that the array is non-decreasing.

## Output

Output the answer in one line.

## Sample Input

```
5 700
100 200 200 300 300
```

## Sample Output

```
3
```

---

# Problem E: Sport Meeting

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Annual Sport meeting in S University starts again. This year, the rule of relay running is modified by president of sports department. The rule after modification is as follows:
The total length of the relay running is L (1<=L<= 10
9
). There are n (0<= n <= 500000) possible places to place a new racer (there is a racer in the start line). Every racer runs to the next racer in front of him and the final racer runs to the finish line. But the number of racers is limited to a number m (1<=m<=n+1). Team of class 1788 does not want any of them to run too much. Therefore, they wish to minimize the longest distance that any one of them needs to run.

## Input

The input contains several test cases. The
first line of each case contains three positive integer L, n, and
m.
Then n lines follow. Each stands for the distance from the start line to the
nth possible place to place new racer, two places will not be the same.

## Output

For each case, output an integer which is the minimium
longest distance that any one of class 1788 needs to run
.

## Sample Input

```
6 1 2
2
25 3 3
11 
2
18
```

## Sample Output

```
4
11
```

## Hint

Arrays.sort() is allowed in this problem.
Since we don't know how many testcases are there, we need to determine whether the input is finished. Here are the sample code:
JAVA:
public static void main(String[] args) {
Scanner scanner =newScanner(System.in);
while(scanner.hasNext()) {
//to do
}
}
C:
#include<stdio.h>
int main(){
int n;
while(scanf("%d",&n)!=EOF){
// do something
}
return 0;
}
C++:
#include<iostream>
int main(){
int n;
while(std::cin>>n){
// do something
}
return 0;
}

---

# Problem F: Catch Neko

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Neko
is running away!
Eve
wants to catch him. At first,
Eve
is standing at the point with coordinates \((x_1,y_1)\), while
Neko
is standing at the point with coordinates \((x_2,y_2)\). For every minute,
Eve
can choose to go up, down, left, or right with 1 unit distance. For instance, if she is at \((x,y)\) now, she can go to \((x,y+1),(x,y-1),(x-1,y)\) or \((x+1,y)\).
Eve
noticed that
Neko
also moves 1 unit distance every minute, but he only moves according to a sequence periodically. The sequence only contains 'U','D','L','R', denoting that Neko moves up, down, left, right respectively.
Eve
is now wondering how many minutes she needs at least to catch
Neko
.

## Input

The first line contains two integers \(x_1,y_1 (0≤x_1,y_1≤10^9)\) —— the initial coordinate of
Eve
.
The second line contains two integers \(x_2,y_2 (0≤x_2,y_2≤10^9)\) —— the initial coordinate of
Neko
.
It is guaranteed that the initial coordinates and destination point coordinates are different.
The third line contains a single integer \(N (1≤N≤10^5)\) —— the length of the sequence \(S\).
The fourth line contains the string \(S\) itself, consisting only four letters \(U, D, L, R\).

## Output

Please output the minimum minutes Eve needs to catch Neko. If she can not catch Neko forever, please output -1.

## Sample Input

```
0 0
4 6
3
DDD
```

## Sample Output

```
5
```

## Hint

Eve can choose not to move at every minute.

---

