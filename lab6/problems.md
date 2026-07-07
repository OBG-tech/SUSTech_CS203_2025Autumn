# LAB6 Problems

---

# Problem A: Leaves

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a tree whose nodes are numbered from 1 to \(n\). You are asked to print all the leaf nodes of the tree in ascending order. The root of the tree is node 1.

## Input

The first line contains one integer \(n\) \((1\le n \le 1\ 000\ 000)\), indicating the number of nodes in the tree.
Then \(n-1\) lines follow. Each line contains two integers \(u,v\) \((1 \le u, v \le n)\) describing an edge, indicating the indices of nodes which form an edge.

## Output

One line contains integers in ascending order.Multiple integers in one line must be separated by one space.

## Sample Input

```
4
1 2
1 3
3 4
```

## Sample Output

```
2 4
```

---

# Problem B: Paths

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a rooted tree numbered from \(1\) to \(n\), each edge has a weight \(w\). The root node of the tree is node \(1\). You are asked to calculate the number of paths that start from the root, terminate in a leaf node, and satisfy the sum of edge weights in the path equals to \(num\).

## Input

The first line contains two integers \(n\) and \(num\)\((1 \leq n \leq 500\ 000, 1 \le num \le 2\ 000\ 000\ 000)\), indicating the number of tree nodes and the target number.
Then \(n-1\) lines follow. Each line contains three integers \(u,v,w\) \((1 \le u,v \le n, 1 \le w \le 100)\) describing an edge. The first two integers are the indices of nodes that form an edge and the last integer indicates the weight of the edge.

## Output

Output an integer which means how many paths satisfying the sum of edge weights in the path equals to \(num\).

## Sample Input

```
6 6
1 2 2
1 3 3
3 4 4
3 5 3
2 6 4
```

## Sample Output

```
2
```

---

# Problem C: Pre, in and post

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

You are given the pre-order and in-order traversal of the binary tree, please find the post-order of this tree.

## Input

The first line will be an integer \(T (1 \leq T \leq 10)\), which is the number of test cases.
For each test data:
The first line contains one integer \(N (1 \leq N \leq 10^3)\)  — the number of nodes of the tree
Then follows two lines:
The first line contains N integers ranging from 1 to N, indicating the pre-order traversal of the tree.
The second line contains N integers ranging from 1 to N, indicating the in-order traversal of the tree.

## Output

For each case, contains one line with N integer, the post-order traversal of the tree.

## Sample Input

```
1
5
1 2 4 3 5
2 4 1 5 3
```

## Sample Output

```
4 2 5 3 1
```

---

# Problem D: Cut the stick

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Lanran wants to cut one stick with length L into exactly N sticks with length \(L_i(i=1,2...N)\), so \(L = \sum{L_i}\). However, the cost to cut one stick in to two pieces is the length of the stick, that means cutting a stick with length x will cost x. Now he wants to know the minimal cost if he cuts stick optimally to get N sticks.

## Input

The first line will be an integer \(T (1 \leq T \leq 100)\), which is the number of test cases.
For each test data:
The first line contains an integer N \((1 \leq N \leq 10^3 )\) — the number of sticks Lanran needs to get.
Then the next one line contains N  integers, the i-th integer \(L_i (1 \leq L_i \leq 10^5)\) indicates the length of N sticks Lanran wants to get.

## Output

For each case, contains one line,  print the minimal minimal cost.

## Sample Input

```
1
4
1 4 2 6
```

## Sample Output

```
23
```

## Hint

不要使用任何与堆和BST相关的STL！

---

# Problem E: Giants

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

There are \(n\)
cities numbered from
\(1\)
to
\(n\)
, and
\(n-1\)
roads connecting these
\(n\)
cities, i.e., it is a tree with
\(n\)
nodes. Each road takes one day for giants to
travel through. City
\(1\)
is a huge city and can host all giants.
However, other cities are small. Each small city can only host one giant
at the same time. Initially, some giants are in small cities. They set
out at the same time and want to gather in city
\(1\)
. In each day, every giant can choose to go to another city or stay at the current city. Please find the minimum needed days for all giants to gather in
city
\(1\)
.

## Input

The first line contains an integer
\(n(2\leq n\leq 400,000)\)
which means the number of cities.
Then \(n-1\)
lines follow. Each line contains two integers
\(u,v(1\leq u, v\leq n)\)
which means a road between city \(u\)
and city \(v\).
Then one line contains an integer \(m(1\leq m\leq n-1)\)
which means the number of giants.
Then one line contains \(m\)
integers which describe the indices of the cities
where these giants are in initially. Different giant is in a different small city initially.

## Output

Print the minimum number of days needed for
all giants to gather in city \(1\).

## Sample Input

```
5
1 2
1 3
3 4
3 5
4
2 3 4 5
```

## Sample Output

```
3
```

## Hint

Explanation for the example: In day 1, two giants in city 2 and 3 can go to city 1. However, two giants in city 4 and 5 cannot both go to city 3 since city 3 is small. One of the two has to stay at the current city in day 1, and arrives in city 1 at the end of day 3. Therefore, the answer is 3.

---

# Problem F: Node Activation

- **Time Limit:** 1 Sec
- **Memory Limit:** 128 MB

## Description

Given a tree whose nodes are numbered from \(1\) to \(n\)
. Each node has a predefined value \(p_i\)
. The task is to assign a non-negative value \(e_i\)
(i.e., \(e_i \geq 0\)
)
for each
node to activate all nodes. A node \(i\)
is
activated if and only if: (1) there exists two different nodes \(j\)
and \(k\)
, and node \(i\)
is on the
path between nodes \(j\)
and \(k\)
(\(j\neq k\),
but node \(i\)
can be
node \(j\)
or node \(k\)
); (2) \(\min (e_j,e_k)\geq p_i\)
. Please find the minimum value of (\(e_1 + e_2 + \cdots + e_n\))
to activate all nodes.

## Input

The first line contains an integer \(n(2\leq n\leq 200,000)\)
which means the number of nodes.
Then \(n-1\)
lines follow. Each line contains two integers \(u,v(1\leq u, v\leq n)\)
which means an edge between node \(u\)
and node \(v\)
.
Then one line contains \(n\)
integers \(p_i(1\leq p_i \leq 10^8)\).

## Output

Print the minimum value of \((e_1+e_2+\cdots +e_n)\)
to activate all nodes.

## Sample Input

```
4
1 2
2 3
2 4
2 3 1 1
```

## Sample Output

```
7
```

## Hint

Explanation for the example: one optimal assignment is \(e_1=3,e_2=0,e_3=3,e_4=1\). Node \(1\) is activated by nodes \(1\) and \(3\). Node \(2\) is activated by nodes \(1\) and  \(3\). Node \(3\) is activated by nodes \(3\) and \(4\). Node \(4\) is activated by nodes \(4\) and \(1\).
Tips: You can choose the node with the maximum \(p_i\) value as the root.

---

