package basic;
public class SumDemo{
    public static void main(String[] args) {
        long total = sumWithLoop(100); 
        System.out.println("Sum of numbers from 1 to 100 is: " + total);
        total = sumWithRecursion(100);
        System.out.println("Sum of numbers from 1 to 100 (Recursion): " + total);
        total = sumWithFormula(100);
        System.out.println("Sum of numbers from 1 to 100 (Formula): " + total);
    }
    static long sumWithLoop(int n){
        long total = 0;
        for(int i=1;i<=n;i++){
            total += i;
        }
        return total;
    }
    static long sumWithRecursion(int n){
        if(n==1){
            return 1;
        }else{
            return n + sumWithRecursion(n-1);
        }
    }
    static long sumWithFormula(int n){
        return (long)n*(n+1)/2;
    }
}