package C19_Recurssion.practise;

import java.util.Scanner;

import C06_VariableAndDataTypes.fib;

public class sum {
    static  int a(){
        return 1;
    }
    static int sum(int n){
        if (n==1) {
            return 1;
        }
        int x = sum(n-1)*n;
        // System.out.println(x);
        return x;
    }

    static int fibo(int n){
        if (n==0) {
            // System.out.println(0);
            return 0;
        }
        if (n==1) {
            return 1;
        }

        int x= fibo(n-2)+fibo(n-1);
        // System.out.println(x);
        return x;
    }


    //reverse a string
    static String rev(String s){
        if (s.length()==0) {
            return "";
        }
        String str = s.charAt(s.length()-1)+rev(s.substring(0, s.length()-1));
        return str;
    }

    //reverse a sentence
    
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter the number");
        // int n = sc.nextInt();
        // int x=sum(6);
        // int x = fibo(7);
        // for (int i = 0; i <= 10; i++) {
        //     System.out.println(fibo(i));
        // }
        // System.out.println(x);

        // System.out.println(rev("harshith"));

        //reverse each word using recursion


        String str ="Akif ulla khan";
        String[] s = str.split(" ");

        for (int i = 0; i < s.length; i++) {
            System.out.print(rev(s[i])+" ");
        }
    }
}
