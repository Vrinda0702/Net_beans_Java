/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bubblesort;

import java.util.Scanner;
public class Bubblesort {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
int num,i,j,temp=0;
System.out.println("enter the number of elements");
num=input.nextInt();
int[] array=new int[num];
System.out.println("enter the elements");
for(i=0;i<num;i++){
array[i] =input.nextInt();
}
for(i=0;i<num;i++) {
for(j=i+1;j<num;j++) {
if(array[j]<array[i]) 
        {
temp=array[i];
array[i]=array[j];
array[j]=temp;
}
}
}
System.out.println("Sorted elements are");
for(i=0; i<num;i++) {
System.out.println(array[i]);
}
    }
    
}
