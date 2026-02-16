package org.example;

public class Calculator {
    public void compute(int a,int b, MathOperation op){
        int ans = op.operate(a,b);
        System.out.println(ans);
    }
}
