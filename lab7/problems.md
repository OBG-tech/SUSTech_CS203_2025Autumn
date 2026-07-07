# LAB7 Problems

---

# Problem A: Judgement [Easy I]

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Please judge whether the given tree is a
heap
.
A
heap
is defined as a binary tree with two additional constraints:
Shape property: a heap is a
complete binary tree
Heap property: the value stored in each node is either greater than or equal to \((\ge)\) or less than or equal to \((\le)\) the the values in the node's children

## Input

The first line will be an integer
T
,which is the number of test cases.\((1\le T\le 10)\) For each test case, the first line will be an integer \(n\) \((1\le n\le 10^5)\).
The second line will be \(n\) integers,\(a_1,a_2,\cdots, a_n\),\((1\le a_i\le 10^9)\). \(a_i\) represents the value of the i-th node, then followed by \(n-1\) lines, each line will be two integers \(x\) and \(y\), which means
y
-th node is a child of
x
-th node. Besides, The left child will appear first (The order of appearance of child nodes is from left to right).

## Output

For each test, print the number of the test cases first, then print YES when the tree is a heap, else print NO.
We guarantee that \(1\le x,y\le n\) and input is a tree.

## Sample Input

```
3
4
1 2 3 4
3 1
3 4
3 2
3
2 1 3
2 1 
2 3
3
2 1 3
3 1
3 2
```

## Sample Output

```
Case #1: NO
Case #2: YES
Case #3: YES
```

---

# Problem B: Meet my friend HEAP!

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

You're required to devise a data structure as follows:
-   It is a complete binary tree
-   The key of each node is larger than its children's (if it has any)
We call it
Heap
. Initially your heap is empty, then you are asked to insert \(N\)
distinct
integers into the heap one by one.
When you insert a new element into the heap, you should:
-   Place it at the leftmost position of the complete binary tree
-   Swap it with its father if it is larger than the key of its father until it becomes the root of the heap or it is smaller than the key of its father
Now little HEAP wants to know the number of swapping times in each insertion.

## Input

The first line contains a single integer \(N(1\leq N\leq 3\times 10^5)\)
The second line contains \(N\) integers \(A_1,A_2,...A_N(1\leq A_i\leq 10^9)\), denoting the integers you are going to insert in order. It is guaranteed that these integers are distinct.

## Output

Output \(N\) integers separated by spaces,  representing the number of swapping times in each insertion.

## Sample Input

```
7
5 4 8 6 2 12 55
```

## Sample Output

```
0 0 1 1 0 2 2
```

## Hint

不要使用任何与堆和BST相关的STL！

---

# Problem C: We only want the smallest

- **Time Limit:** 3 Sec
- **Memory Limit:** 128 MB

## Description

We construct an array \(C\) out of two given array \(A\) and \(B\) such that each element in array \(C\) is the product of an element in \(A\) and an element in \(B\). For example, we have \(A=[1,2,1]\) and \(B=[5,2]\) , then \(C=[5,2,10,4,5,2]\)
Now we only want to know the first \(K\) smallest element of array \(C\).

## Input

The first line contains three integers \(N\), \(M\) and \(K\), denoting the length of array \(A\), the length of array \(B\) and \(K\) smallest respectively.\((1\leq N,M\leq 5\times 10^5),K\leq Min(5\times 10^5,N\times M)\)
The second line contains \(N\) integers \(A_1,A_2,...A_N(1\leq A_i\leq 10^9)\)
The third line contains \(M\) integers \(B_1,B_2,...B_M(1\leq B_i\leq 10^9)\)

## Output

Output \(K\) integers separated by spaces in ascending order, denoting the first \(K\) smallest elements in \(C\).

## Sample Input

```
3 2 6
1 2 1
5 2
```

## Sample Output

```
2 2 4 5 5 10
```

## Hint

不要使用任何与堆和BST相关的STL！

---

# Problem D: Funny Fluffy Tuzi

- **Time Limit:** 3 Sec
- **Memory Limit:** 512 MB

## Description

Fluffy Funny
Tuzi
(FFT) has \(N\) piles of carrot lining up in a line, the \(i^{th}\) of which has \(a_i\) carrots.
Tuzi
wants as many carrots as possible. It can magically merge two adjacent piles \(a_{i}, a_{i+1}\) to produce a new pile with \((a_{i} \oplus a_{i+1}) + 1\) carrots. Here \(\oplus\) means binary xor.
Nevertheless,
Tuzi
does not want to think optimally. Everytime it will pick the pile with the least carrots, and merge it with one of its adjacent pile(s) so that the new pile has the maximum possible number of carrots.
If multiple piles contain the least number of carrots, then the left-most such pile is chosen.
If for the chosen pile there are two merge choices and both choices yield a pile with the same number of carrots, the the left adjacent pile is merged.
Tuzi
will keep merging until there is only one pile of carrots. It wonders how many carrots it can eventually obtain.

## Input

The first line contains an integer \(N\).
The second line contains \(N\) integers \(a_1, a_2, \dots, a_N\).
输入限制
\(1 \le N \le 500000\)
\(0 \le a_i < 2^{30}\)
It is guaranteed that anytime any pile contains less than \(2^{31}\) carrots.

## Output

Output a single number: the number of carrots in the final pile.

## Sample Input

```
5
3 6 6 7 1
```

## Sample Output

```
7
```

## Hint

不要使用任何与堆和BST相关的STL！

---

# Problem E: Nth Element in Sliding Window [Hard I]

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a sequence \(a_1, a_2,\cdots, a_m\), there is a sliding window of size \(k\) from the very left of the sequence to the very right. You can only see the \(k\) numbers in the window. Each time the sliding window moves right by one position.
For each time there is an integer \(n_i\), you are asked the \(n_i\)-th element in the window. The k-th element indicates that the element will be in the k-th position after sorting in ascending order.

## Input

The first line contains two integers \(m\) and \(k\), \((1 \le m \le 10^5,1\le k\le m)\)
The second line contains m distinct integers separated by space \(a_i\)\((-2147483648\le a_i \le 2147483647)\).
The next line contains \(m-k+1\) integers separated by space \(n_i\)\((1\le n_i\le k)\)

## Output

Output \(m-k+1\) lines, each line contain a number represented the answer to each window

## Sample Input

```
6 3
201 91 29 13 11 -5
3 1 2 1
```

## Sample Output

```
201
13
13
-5
```

## Hint

Balanced binary search tree

---

# Problem F: Pet Adoption [Hard II]

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Lanran opened a pet adoption center. Each pet has a characteristic value  \((0<p<2^{31})\) and each adopter also has a value \(q\) \((0<q<2^{31})\).
Lanran needs to provide the following services:
For a pet with characteristic value \(p\) arriving, it will be adopted by a person staying in the center whose \(q\) is
the minimum closest
to \(p\) or stay in the center if there is no adopter left.
For an adopter with value \(q\) arriving, he/she will choose a pet staying in the center whose \(p\) is
the minimum closest
to \(q\) or stay in the center if there is no pet left.
\(a\) is
the minimum closest
to \(v\) in set \(S\) if and only if:
for all \(a_x\in S\) there is \(|a-v|\le |a_x-v|\)
for all \(a_i\in S\) and \(|a-v|=|a_i-v|\) there is \(a\le a_i\)
the dissatisfaction for each adoption is defined as \(|p-q|\)

## Input

The first line is a positive integer \(n\) (\(n\le 80000\)), which represents the total number of pets and adopters who come to the adoption center. The next n lines describe the pets and adopters who came to the adoption center in the order of arrival. Each line has two positive integers a, b, where a=0 for pets, a=1 for adopters, and b for character values.

## Output

A positive integer representing the sum of the dissatisfaction of all adopted adopters of pets.

## Sample Input

```
5                  
0 2                      
0 4                         
1 3
1 2
1 5
```

## Sample Output

```
3
```

## Hint

\(|3-2| + |2-4|=3\) and the last adopter has no pets to adopt.

---

