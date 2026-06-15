/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication7;

import java.util.Scanner;

interface Bank{
void deets();
void ir();
}
class Axis implements Bank{
String name;
String bank_n;
int id,yr,bal,roi,am,tot;
Axis(){
name= new String();
id=0;
yr=0;
bal=0;
roi=5;
am=0;
tot=0;
bank_n="Axis";
}
@Override
public void deets() {
Scanner input=new Scanner(System.in);
System.out.println("Name: ");
name= input.next();
System.out.println("Cust_id: ");
id= input.nextInt();
System.out.println("Year: ");
yr= input.nextInt();
System.out.println("Balance: ");
bal= input.nextInt();
}
@Override
public void ir() {
am=(bal*yr*roi)/100;
tot=am+bal;
System.out.print("name\t\tid\t\tyear\t\tbank\t\tbal\t\trate of interest\ttotal amount\n ");
System.out.print(name+"\t\t"+id+"\t\t"+yr+"\t\t"+bank_n+"\t\t"+bal+"\t\t"+roi+"\t\t\t"+tot+"\n");
}
}
class ICIC implements Bank{
String name;
String bank_n;
int id,yr,bal,roi,am,tot;
ICIC(){
name= new String();
id=0;
yr=0;
bal=0;
roi=7;
am=0;
tot=0;
bank_n="ICIC";
}
@Override
public void deets() {
Scanner input=new Scanner(System.in);
System.out.println("Name: ");
name= input.next();
System.out.println("Cust_id: ");
id= input.nextInt();
System.out.println("Year: ");
yr= input.nextInt();
System.out.println("Balance: ");
bal= input.nextInt();
}

@Override
public void ir() {
am=(bal*yr*roi)/100;
tot=am+bal;
System.out.print("name\t\tid\t\tyear\t\tbank\t\tbal\t\trate of interest\ttotal amount\n ");
System.out.print(name+"\t\t"+id+"\t\t"+yr+"\t\t"+bank_n+"\t\t"+bal+"\t\t"+roi+"\t\t\t"+tot+"\n");
}

}
class SBI implements Bank{
String name;
String bank_n;
int id,yr,bal,roi,am,tot;
SBI(){
name= new String();
id=0;
yr=0;
bal=0;
roi=8;
am=0;
tot=0;
bank_n="SBI";
}
@Override
public void deets() {
Scanner input=new Scanner(System.in);
System.out.println("Name: ");
name= input.next();
System.out.println("Cust_id: ");
id= input.nextInt();
System.out.println("Year: ");
yr= input.nextInt();
System.out.println("Balance: ");
bal= input.nextInt();
}

@Override
public void ir() {
am=(bal*yr*roi)/100;
tot=am+bal;
System.out.print("name\t\tid\t\tyear\t\tbank\t\tbal\t\trate of interest\ttotal amount\n ");
System.out.print(name+"\t\t"+id+"\t\t"+yr+"\t\t"+bank_n+"\t\t"+bal+"\t\t"+roi+"\t\t\t"+tot+"\n");
}

}
public class JavaApplication7 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
int choice;
System.out.print("Enter\n 1)Axis\t\t2)ICIC\t\t3)SBI\n");
choice= input.nextInt();
Axis a = new Axis();
ICIC i = new ICIC();
SBI s = new SBI();
switch(choice){
case 1:
a.deets();
a.ir();
break;
case 2:
i.deets();
i.ir();
break;
case 3:
s.deets();
s.ir();
break;
default:
System.out.println("invalid choice");
break;
}
    }
    
}
