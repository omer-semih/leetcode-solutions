// LeetCode 509: Fibonacci Number
// https://leetcode.com/problems/fibonacci-number/description/?envType=problem-list-v2&envId=dynamic-programming


// DP solution
class Solution {
    public int fib(int n) {
        if(n<2) return n;

        int[] fibonacci = new int[n+1];
        fibonacci[0]=0;
        fibonacci[1] = 1;

        for(int i=2;i<fibonacci.length;i++){
            fibonacci[i] = fibonacci[i-1] + fibonacci[i-2];
        }

        return fibonacci[n];
    }
}