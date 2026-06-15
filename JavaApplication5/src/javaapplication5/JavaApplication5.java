/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication5;

import java.util.Scanner;

class Person {
String name;
int age;
String department;
Person()
{
age=0;
name= new String();
department= new String();
}
void read()
{
Scanner input=new Scanner(System.in);
System.out.println("Name: ");
name= input.next();
System.out.println("Age: ");
age= input.nextInt();
System.out.println("Department: ");
department= input.next();
}

}
class Student extends Person {
int m1,m2,m3;
int reg_no;
int total;
int average;
Student()
{
super();
m1=0;
m2=0;
m3=0;
reg_no=0;
total=0;
average=0;
}
void read()
{
super.read();
Scanner input=new Scanner(System.in);
System.out.println("Reg_no: ");
reg_no= input.nextInt();
System.out.println("m1: ");
m1= input.nextInt();
System.out.println("m2: ");
m2= input.nextInt();
System.out.println("m3: ");
m3= input.nextInt();
}
void calculate()
{
total=m1+m2+m3;
average=total/3;
}
void display5()
{
System.out.print(reg_no+"\t\t"+name+"\t\t"+age+"\t\t"+department+"\t\t"+m1+"\t\t"+m2+"\t\t"+m3+"\t\t"+total+"\t\t\t"+average+"\t\t \n");
}
}
class Faculty extends Person {
int faculty_ID, B_salary, HRA, DA,Tax,tot_sal;
Faculty()
{
super();
faculty_ID=0;
B_salary=0;
HRA=0;
DA=0;
Tax=0;
tot_sal=0;
}
void read3()
{
super.read();
Scanner input=new Scanner(System.in);
System.out.println("faculty_ID: ");
faculty_ID= input.nextInt();
System.out.println("Basic salary: ");
B_salary= input.nextInt();
System.out.println("HRA: ");
HRA= input.nextInt();
System.out.println("DA: ");
DA= input.nextInt();
System.out.println("Tax: ");
Tax= input.nextInt();
}
void calculate1()
{
tot_sal=(B_salary+HRA+DA)-Tax;
}
void display1()
{
System.out.print(faculty_ID+"\t\t"+name+"\t\t"+age+"\t\t"+department+"\t\t"+B_salary+"\t\t"+HRA+"\t\t"+DA+"\t\t"+Tax+"\t\t\t"+tot_sal+"\t\t ");
}
}
public class JavaApplication5 {
    public static void main(String[] args) {
       int choice,n,m,i,y;
System.out.println("Enter 1 for student details or 2 for faculty details ");
Scanner input=new Scanner(System.in);
choice= input.nextInt();
if(choice==1){
System.out.println("Enter number of students");
n= input.nextInt();
Student s1[]=new Student[n];
for(i=0;i<n;i++){
        s1[i]=new Student();
s1[i].read();
s1[i].calculate();
}
System.out.print("reg_no\t\tname\t\tage\t\tdepartment\tm1\t\tm2\t\tm3\t\ttotal marks\t\taverage\n ");
for(i=0;i<n;i++){ 
        s1[i].display5();
}
System.out.println("Enter the reg_no to be searched: ");
y=input.nextInt();
for(i=0;i<n;i++){
    if(s1[i].reg_no==y){
System.out.print("reg_no\t\tname\t\tage\t\tdepartment\tm1\t\tm2\t\tm3\t\ttotal marks\t\taverage\n ");
s1[i].display5();
}
}
}
else{
System.out.println("Enter number of faculty");
m= input.nextInt();
Faculty f1[]=new Faculty[m];
for(i=0;i<n;i++){
    f1[i]=new Faculty();
f1[i].read3();
f1[i].calculate1();
}
System.out.print("faculty_ID:\t\tname\t\tage\t\tdepartment\tBasic salary\t\tHRA\t\tDA\t\tTax\t\ttotal salary\n ");
for(i=0;i<n;i++){
    f1[i].display1();
}
System.out.println("Enter the faculty_id to be searched: ");
y=input.nextInt();
for( i=0;i<n;i++){
    if(f1[i].faculty_ID==y){
System.out.print("faculty_ID:\t\tname\t\tage\t\tdepartment\tBasic salary\t\tHRA\t\tDA\t\tTax\t\ttotal salary\n ");
f1[i].display1();
}
}
}
    }
}
