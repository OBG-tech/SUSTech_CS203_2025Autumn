/*FSA:
自动匹配算法
  a a b a a a b b 匹配状态
a 1 2 2 4 5 6
b 0 0 3 0 0 3 7 8

KMP:求next[]数组：最长真公共前后缀
abacaba 最长真公共前后缀=aba length=3
abacab l=2
abaca l=1
abac l=0
aba l=1
ab l=0
a l=0

curi
curj

 */