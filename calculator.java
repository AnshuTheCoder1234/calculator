import java.util.Scanner;

public class calculator {
   public static void main(String[]args) {
    System.out.println("A simple calculator.");

    Scanner sc1 = new Scanner(System.in);
    System.out.println("Enter the number:");
    int num1 = sc1.nextInt();
    System.out.println("Enter the second number:");
    int num2 = sc1.nextInt();

    Scanner sc2 = new Scanner(System.in);
    System.out.println("Select the operation:(+,-,*,/): ");
    char operation = sc2.next().charAt(0);

    if(operation == '+')
        System.out.println(num1+num2);
    else if(operation == '-')
        if(num1>num2)
            System.out.println(num1-num2);
        else
            System.out.println(num2-num1);
    else if(operation == '*')
        System.out.println(num1*num2);
    else if(operation == '/')
        if(num1>num2)
            System.out.println(num1/num2);
        else
            System.out.println(num2/num1);
    else
        System.out.println("Invalid Operator. Please select an operator from the options given above.");        

   } 
}
