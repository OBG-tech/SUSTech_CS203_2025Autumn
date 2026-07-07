# LAB3 Problems

---

# Problem A: Polynomial Summation

- **Time Limit:** 1 Sec
- **Memory Limit:** 512 MB

## Description

Given two polynomials with
n
and
m
terms, please calculate the
sum
of the two polynomials.
Inputs and outputs are
exponentially
larger to smaller

## Input

The first line has two numbers:
n and m (0<n,m<1000000)
The next
n
lines are the
coefficients
and
exponents
of the terms in the first polynomial.
After that, the next
m
lines, are the
coefficients
and
exponents
of the terms in the second polynomial.
The values of all
coefficients
and
exponents
are in the range
(-1e9,1e9)

## Output

The first line is an integer
k
, it is the number of terms in the result.
The next
k
lines are the
coefficients
and
exponents
of the result.

## Sample Input

```
2 2
1 3
2 1
1 4
2 3
```

## Sample Output

```
3
1 4
3 3
2 1
```

## Hint

The introduction of Polynomial is
https://en.wikipedia.org/wiki/Polynomial
You need this. Java FastIO template:
https://paste.ubuntu.com/p/6ybMcVXvz5/
in this lab !

---

# Problem B: Help Narnal

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Narnal is a huge fan of vim, so he has created a text editor
called Vinux, which can only edit one line with several operations. Each line
has an invisible undeletable tail character called EOL (end of line), which
will always stay at the end of the line in any circumstance.
Notice that the undeletable property of EOL means that EOL will
revive immediately at the end of the line whenever it vanishes (been replaced
or deleted).
He wants to covert a
one-line
keyboard input containing
operations and digits into a
one-line
real
input with only digits.
Only the following operations are available:
r: next single input would replace the current character;
I: move the character pointer to the head of the line;
H: left shift the current character pointer unless it is at the
leftmost place;
L: right shift the current character pointer unless it is at the
rightmost place;
x: delete the current character;
Otherwise, each input would insert before the current character.

## Input

First line will be a positive integer \(T\), which is the number of test cases.
In each test case, the first line would be an integer \(n\) for the length of the keyboard input of Vinux. Then the following line represents the keyboard input of Vinux.
\(T \leq 20, 20 \leq n \leq 10^{5}\). The aiming real input only contains digits without blanks. The input would always be valid (the input after
r
would never be an operation character).

## Output

For each case, output one line shows the real input without EOL.

## Sample Input

```
2
25
12345HHHr9Ir000LLLLL876Ix
20
r60xxxxHx4xHH3III1I2
```

## Sample Output

```
002945876
2134
```

## Hint

The explanation of the second testcase.
r6: 6EOL
r60: 06EOL
r60x: 0EOL
r60xx: 0EOL
r60xxx: 0EOL
r60xxxx: 0EOL
r60xxxxH: 0EOL
r60xxxxHx: EOL
r60xxxxHx4: 4EOL
r60xxxxHx4x: 4EOL
r60xxxxHx4xH: 4EOL
r60xxxxHx4xHH: 4EOL
r60xxxxHx4xHH3: 34EOL
r60xxxxHx4xHH3III: 34EOL
r60xxxxHx4xHH3III1: 134EOL
r60xxxxHx4xHH3III1I2: 2134EOL

---

# Problem C: Black era

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

The war in Ursus has broken out!  Now, Wamiya and her teammates have to escape from this dangerous place immediately. In order to avoid the falling objects from the surrounding buildings, all the team members are lined up in a row while moving forward. In order to defend against enemy attacks, Wamiya should also constantly change the form of the team by exchanging two parts of the row, i.e., she will specify two continuous parts in the row, and exchange their locations without changing anything inside each part.  There will be \(N\) members in the team, and Wamiya will give \(M\) orders one by one. Given the initial team, what will be the final team after their escape?

## Input

First line contains one integer \(T\), indicating that there will be \(T\) cases.
For each case, the first line will be two integers \(N\) and \(M\). \(N\) is the number of the members in the team, and \(M\) is the number of orders.
The second line will be \(N\) integers, indicating the initial formation of the team. Each number is unique and represents the ID of the member. We guarantee that ID is in the range of \([0, N - 1]\).
The following \(M\) lines represent \(M\) orders.  In each line, there are four integers \(x_1, y_1, x_2, y_2\), which mean the part \([x_1, y_1]\) (starting from member with ID \(x_1\) and ending at the member with ID \(y_1\)), should exchange the position with part \([x_2, y_2]\).
\(T \leq 5, 1 \leq N, M \leq 10^{5}\). We guarantee that in each order, members with ID \(x_1, y_1, x_2, y_2\) will be arranged in order from front to back in the row. Notice that \(x_1\) could be equal to \(y_{1}\) and \(x_{2}\) could be equal to \(y_{2}\).

## Output

For each case, output \(N\) integer in one line to represent the final team consisting of member IDs.

## Sample Input

```
1
10 2
0 6 5 1 2 3 4 8 7 9
6 4 7 9
0 8 6 5
```

## Sample Output

```
6 5 0 7 9 8 1 2 3 4
```

---

# Problem D: LowbieH's best friend

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Skylar is LowbieH's best friend, so every day LowbieH gives Skylar
a gift. There are totally \(n\) days. LowbieH will give Skylar a gift of value
\(v_i\) on day \(i\) (\(i = 1, 2, \dots, n\)).
On odd days (\(i \mod 2 = 1\)),
Skylar will celebrate, inspect the gifts, and wonder
the median of values of all gifts received.
Can you help her to solve it?
Formally, for \(k = 1, 3, \dots, 2 \lfloor \frac {n+1}{2} \rfloor - 1\), please print out the median of \(v_1, v_2, \dots, v_k\).

## Input

The first line will be an integer T(1 <= T <= 10), which is the number of test cases.
For each test case, the first will be an integer n. Then there will be n integers, represeenting the gift values
\(v_1\), ... ,
\(v_n\)
.
( 1 <= n <= 300000, 0 <= \(v_i\) <= 300000)

## Output

For each test case, output the median gift
values every odd days.

## Sample Input

```
1
5
1 2 3 4 5
```

## Sample Output

```
1 2 3
```

---

# Problem E: Minimum Difference

- **Time Limit:** 4 Sec
- **Memory Limit:** 256 MB

## Description

Given a sequence a with n items, the weights of each item are
\(a_i\)
.
We define
the minimum weight difference
of \(a_i\)
as \(h_i = min_{j>i}|a_j−a_i|\)
.
Please compute
the minimum weight difference
of each item.

## Input

The first line has a integer n (2≤n≤2×10^6).
The second line has n space-separated integers:
\(a_1,a_2,…,a_n\)
all the elements of the array a \((1≤a_i≤10^9)\).

## Output

Print
space-separated integers:
\(h_1,h_2,…,h_{n−1}.\)

## Sample Input

```
5
1 2 3 4 5
```

## Sample Output

```
1 1 1 1
```

## Hint

It can be solved in a simple and efficient way by using
sorting algorithm
and
linked list
elegantly, .
Please note that the size of input might be really large, so you might want to use an efficient way to read the input data.

---

# Problem F: Non-decreasing sequence

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a sequence
{\(a_i\)}
of length n, we define a[i]
is a
decreasing number
if a[i-1]>a[i]
(i-1 > 0 ) or a[i]>a[i+1]
(i+1<=n).
Please process the given sequence by deleting the decreasing numbers in it.
In each turn you should delete
all the decreasing numbers
in the given sequence
at the same time
.
The processing procedure will be terminated until the given sequence does no have decreasing number.

## Input

The first line of input contains an integer T(1<=T<=10) which is the total number of test cases.
For each test case, there are two lines.
The first line contains a integer n, \(n <= 100000\).
The second line contains n integers, representing the sequence {\(a[i]\)} (1<=\(a_i\)<=100000)

## Output

One line per test case, represents the final result

## Sample Input

```
2
10
1 4 4 3 2 8 9 4 5 7
5
1 8 6 2 4
```

## Sample Output

```
1 4 7
1 4
```

---

