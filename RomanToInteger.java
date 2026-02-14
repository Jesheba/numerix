package SelfJavaPractice;
import java.util.Scanner;
public class RomanToInteger {
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Welcome to Roman Number to Integer Converter");
        System.out.println("Enter The Roman Number: ");
        String roman = sc.nextLine().toUpperCase();
        int result=0,num=0,prev=0;
        for(char ch : roman.toCharArray()){
            switch(ch){
                case 'I':
                num = 1;
                break;
                case 'X':
                num = 10;
                break;
                case 'V':
                num = 5;
                break;
                case 'L':
                num = 50;
                break;
                case 'C':
                num = 100;
                break;
                case 'D':
                num = 500;
                break;
                case 'M':
                num = 1000;
                break;
            }
            if (num>prev)
            result = result + num - 2 * prev;
            else
            result = result + num;
            prev = num;
        }
        System.out.println("Integer: " +result);
    }
}
