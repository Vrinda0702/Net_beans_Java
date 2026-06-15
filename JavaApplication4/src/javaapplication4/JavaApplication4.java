/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

import java.util.Scanner;

class distance{
int feet;
int inches;
distance(){
feet=0;
inches=0;
}
distance(int x,int y){
feet=x;
inches=y;
}
void setdistance(){
Scanner input=new Scanner(System.in);
System.out.println("enter feet");
feet=input.nextInt();
System.out.println("enter inches");
inches=input.nextInt();
}
void sum(distance x,distance y){
int f=0;
int i=0;
f=x.feet+y.feet;
if((x.inches+y.inches)<12){
i=x.inches+y.inches;
}
else{
i=x.inches+y.inches-12;
f++;
}
System.out.println("total feet= "+f+"total inches = "+i);
}
}

public class JavaApplication4 {

    public static void main(String[] args) {
        distance d1=new distance();
distance d2=new distance();
d1.setdistance();
d2.setdistance();
d1.sum(d1, d2);
    }
    
}
