package org.example;
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionalInterfaceAssignment2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        BinaryOperator<Double> op = null;
        while(true){
            System.out.println("1)Add 2)Sub 3)Divide 4)Multiply 5)Power 6)Exit");
            System.out.print("Enter choice:");
            int n = sc.nextInt();

            switch(n){
                case 1:
                    op = (x,y) -> x+y;
                    break;
                case 2:
                    op = (x,y) -> x-y;
                    break;
                case 3:
                    op = (x,y) -> x/y;
                    break;
                case 4:
                    op = (x,y) -> x*y;
                    break;
                case 5:
                    op = (x,y) -> Math.pow(x,y);
                    break;
                case 6:
                    return;
            }
            System.out.print("Enter number1:");
            double n1 = sc.nextDouble();
            System.out.print("Enter number2:");
            double n2 = sc.nextDouble();
            Double result = op.apply(n1,n2);
            System.out.println(result);
        }
    }
}
