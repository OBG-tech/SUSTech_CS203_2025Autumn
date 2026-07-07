# LAB4 Problems

---

# Problem A:  Brackets Matching

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

There are n brackets, and you want to know whether they are matched. The brackets will only contain {, }, (, ), [, ]. Here is the matching rules. For example, {{[}]} is not matching, but [{{}}()] is matching. Please write a program to check whether the given string is matched or not.

## Input

The ﬁrst line will be an integer T, which is the number of test cases. (1 <= T <= 10)
For each test case, the ﬁrst line will be an integer n ( 1 <= n <= 30000)
Then there is a line with n brackets.

## Output

For each test case, print YES if the test case is a matching case. Otherwise, print NO.

## Sample Input

```
7
1
(
2
()
2
{]
6
[(){}]
4
(])[
8
[[{{}}]]
6
[][{]]
```

## Sample Output

```
NO
YES
NO
YES
NO
YES
NO
```

---

# Problem B: Cinema

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

SUSTech Cinema is open for business! There are two ticket offices and all the students form two queues. It takes each student one minute to buy his ticket(s). The students can be separated into \(n\)
groups each with one or two people.
To save time, two students in the same group will not queue up in the same line.
For the two-students group,  if one group member has bought the tickets,
the other one will leave the queue immediately
. Also, if two students get to the ticket windows at the same time, then
they will buy their own ticket respectively
.
Now LowbieH will give the description of the queueing situation, can you tell him the waiting time for each group?

## Input

The first line contains three integer \(n,\ p,\ q(1 \leq p,\ q \leq n \leq 100000)\), which are the number of groups and the lengths of the two queues. The following two lines consist of serial numbers (range from \(1\) to \(n\)) in each queue separately. Two same serial numbers stand for a two-people group.

## Output

Output the waiting time of each group in order.

## Sample Input

```
5 4 5
1 2 3 4
2 4 1 3 5
```

## Sample Output

```
1 1 2 2 3
```

## Hint

Minute 0: 1 2 3 4; 2 1 4 3 5
Minute 1: 3 4; 4 3 5
Minute 2: Nobody; 5

---

# Problem C: Playroom

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

LowbieH and Peggy are in the playroom to figure out an interesting problem. Given a string of matched parenthesis \(s\), the scoring rules are defined by:
1. If \(s=()\), then \(score(s)=1\).
2. If \(t\) is another string of matched parenthesis, then \(score(s+t)=score(s)+score(t)\).
3. \(score\Bigl((s)\Bigr) = score(s)*2\).
LowbieH and Peggy want to calculate the score of given string quickly, can you help them? Since the answer may be very large, you only need to tell them the score after
mod
\(514329\).

## Input

One line a string. It contains only parenthesis and is perfect matched. The length of input will not exceed \(100000\).

## Output

One line an integer, denoting the score (
mod
\(514329\)).

## Sample Input

```
((()())())
```

## Sample Output

```
10
```

## Hint

\(score\Bigl(((()())())\Bigr) = ((1 + 1) * 2 + 1) * 2 = 10\)

---

# Problem D: Exciting Spider

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Ancient Spider is a very popular card game, and Vince loves to play it. Today he wants to play Ancient Spider again, but he changes the rule to make it more
exciting
. At the beginning of the game, Vince has an empty slot on the table. There are n different cards numbered from 1 to n, and Vince will receive them one by one in a given order and put the cards onto the top of the slot. At any time, Vince can pick up a card from the top of slot and discard it. If Vince discards all n cards, the game is over. Vince wants you to help him find the smallest lexicographical order among all possible discarding orders at the end of the game.
If you don't know the concept of lexicographical order, you can see the reference in the following link:
https://en.wikipedia.org/wiki/Lexicographical_order

## Input

The first line is an integer T, which is the number of test cases.
Each test case contains two lines. The first line has an integer, n.
The second line contains a sequence A of length n, which is a permutation of 1 to n, representing the order Vince receives the cards.
(1<=T<=5, 1<=n<=300000)

## Output

For each test case, print n integers in a line, which is the order discarding the card with the smallest lexicographical order.

## Sample Input

```
2
3
1 3 2
4
3 4 1 2
```

## Sample Output

```
1 2 3
1 2 4 3
```

---

# Problem E: Magic Sequences

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

IceRuler has a sequence A = [a
1
,a
2
,...,a
n
]. With a magic number m, he wants you to tell him the maximum element in these intervals [a
1
,..a
m
], [a
2
,...a
m+1
],...[a
n-m+1
,...,a
n
].

## Input

The first line is the magic number m.  
 	The second line contains n integers, where the i-th integer repersents the integer ai.  
 	Input ends with a number -1.  
 	Constraints:   
 	             1 ≤ m < n, 1 ≤ n ≤ 2000000, 0 ≤ ai ≤ 1000000000

## Output

Print one integer K in one line, represents the XOR sum of the maxmium elements in a[i]..a[i +m-1]s. K =  the max number in [a1,..am] ⊕  the max number in [a2,..am+1] .......⊕ the max number in [an-m+1,..an]. ⊕ is the bit operation exclusive OR.

## Sample Input

```
5
121 123 122 13 12 12 52 2 6 7 32 7 324 34 124 213 214 1412 -1
```

## Sample Output

```
1178
```

## Hint

Easy pro.

---

# Problem F: Fencing Hall

- **Time Limit:** 2 Sec
- **Memory Limit:** 128 MB

## Description

Dateri has a magic sequence and LowbieH is interested in it. Dateri promises that if LowbieH can answer his question, then he will play fencing with LowbieH
. We denote the magic sequence by \(\{a_n\}\) and Dateri will choose a lucky number \(k\). He asks LowbieH to find length of the longest
consecutive subsequence
such that the absolute difference between any two number in the subsequence should not exceed \(k\). Can you help LowbieH?

## Input

The first line contains two integers \(k(0 \leq k \leq 2*10^9)\) and \(n(1 \leq n \leq 3 * 10^6)\).
The second line contains \(n\) integers \(a_1,\cdots,a_n(1 \leq a_i \leq 2 * 10^9,\ 1 \leq i \leq n)\).

## Output

One line contains the answer, i.e. the length of the longest available consecutive subsequence.

## Sample Input

```
3 9
5 1 3 5 8 6 6 9 10
```

## Sample Output

```
4
```

## Hint

There are two available consecutive subsequences : \(\{5,8,6,6\}\) and \(\{8,6,6,9\}\).

---

