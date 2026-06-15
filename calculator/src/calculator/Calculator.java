/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator;

/**
 *
 * @author Vrinda
 */
public class Calculator {
    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */



/**
 *
 * @author 2260454
 */
public class Program1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int select=0,num1,num2;
        while(select!=5){
        System.out.println("Enter the choice");
        System.out.println("1. Addition");
        System.out.println("2. subtraction");
        System.out.println("3. multiplication");
        System.out.println("4. division");
        System.out.println("5. exit");
        select = input.nextInt();
            switch(select){
                case 1:
                    System.out.println("Enter the numbers ");
                    num1 = input.nextInt();
                    num2 = input.nextInt();
                    System.out.println("sum= "+(num1+num2));
                    break;
                case 2:
                    System.out.println("Enter the numbers ");
                    num1 = input.nextInt();
                    num2 = input.nextInt();
                    System.out.println("difference= "+(num1-num2));
                    break;
                case 3:
                    System.out.println("Enter the numbers ");
                    num1 = input.nextInt();
                    num2 = input.nextInt();
                    System.out.println("product= "+(num1*num2));
                    break;
                case 4:
                    System.out.println("Enter the numbers ");
                    num1 = input.nextInt();
                    num2 = input.nextInt();
                    System.out.println("quotient= "+(num1/num2));
                    break;
                default: 
                    break;
            }
        }
    }
}


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
