package org.example;
import java.util.*;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionalInterfaceAssignment1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        UnaryOperator<String> uo = null;
        while(true){
            System.out.println("1) Shout 2)Sleep 3)Reverse 4)Exit");
            int n = sc.nextInt();
            switch(n){
                case 1:
                    uo = s -> s.toUpperCase() + " !!!";
                    break;
                case 2:
                    uo = s -> s.toLowerCase() + " :(";
                    break;
                case 3:
                    uo = s -> new StringBuilder(s).reverse().toString();
                    break;
                case 4:
                    return;
             }
            System.out.print("Enter String:");
            String str = sc.next();
            System.out.println(uo.apply(str));

        }
    }
}
