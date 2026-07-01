package Recursion;

public class Main {

    // recursion = when a thing is defined in terms of itself. - wikipedia
    // Apply the result of a procedure, to a procedure.
    // A recursive method calls itself. Can be a substitute for iteration.
    // Divide a problem into sub-problems of the same type as the original.
    // Commonly used with advancted sorting algorithms and navigating trees.

    // Advantages
    // easier to read/write
    // easier to debug

    // Disadvantages
    // Sometimes slower
    // Uses more memory
    public static void main(String[] args) {
        System.out.println(power(2, 8));
    }
    private static int power(int base, int exponent){
        if(exponent < 1) return 1; // base case
        return base * power(base, exponent - 1); // recursive case
    }
}
