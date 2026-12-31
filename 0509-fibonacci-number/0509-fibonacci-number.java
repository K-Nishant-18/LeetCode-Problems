class Solution {
    public int fib(int n) {
        int[] memory = new int[n+1];
        Arrays.fill(memory, -1);

        return calFib(n, memory);
       
    }

    public int calFib(int n, int[] memory){
        if(n==0) return 0;
        if(n==1) return 1;

        if(memory[n]!=-1) return memory[n];

        return memory[n] = calFib(n-1, memory) + calFib(n-2, memory); 
    }
}