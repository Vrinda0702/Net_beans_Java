/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication8;

import java.util.Scanner;

abstract class anonymous {
     abstract void print();
}
public class JavaApplication8 {
int x,y;
Scanner a = new Scanner (System.in);
void getdet(){
    System.out.println("enter the value of x :");
x=a.nextInt();
System.out.println("enter the value of y :");
y=a.nextInt();
}
class inner{
  int sum,avg;
 void printer(){
  sum=x+y;
   avg=sum/2;
System.out.println("total : "+sum);
System.out.println("average :"+avg);
}
}
    public static void main(String[] args) {
      anonymous an= new anonymous (){
void print(){
System.out.println("anonymous class");
}
};
JavaApplication8 m= new JavaApplication8();
JavaApplication8.inner x =m.new inner();
m.getdet();
x.printer();
an.print();
    }
    
}
