/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
class NewClass extends JFrame implements ActionListener{
     JLabel num1, num2;
JTextField input1;
JTextField input2;
JButton addition;
JButton subtraction;
JButton multiplication;
JButton division;
JLabel result;
JPanel panel;
NewClass(){
num1= new JLabel("First number");
num2= new JLabel("second number");
input1= new JTextField();
input2= new JTextField();
addition=new JButton("add");
subtraction=new JButton("sub");
multiplication=new JButton("mul");
division=new JButton("div");
panel = new JPanel();
result = new JLabel();
num1.setBounds(50, 50, 200, 30);
num2.setBounds(50, 100, 200, 30);
input1.setBounds(200, 50, 200, 30);
input2.setBounds(200, 100, 200, 30);
result.setBounds(200, 300, 200, 30);
addition.setBounds(100, 200, 100, 30);
subtraction.setBounds(200, 200, 100, 30);
multiplication.setBounds(300, 200, 100, 30);
division.setBounds(400, 200, 100, 30);
panel.setLayout(null);
addition.addActionListener(this);
subtraction.addActionListener(this);
multiplication.addActionListener(this);
division.addActionListener(this);
panel.add(num1);
panel.add(num2);
panel.add(input1);
panel.add(input2);
panel.add(addition);
panel.add(subtraction);
panel.add(multiplication);
panel.add(division);
panel.add(result);
add(panel);
setSize(500,500);
setVisible(true);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}

@Override
public void actionPerformed(ActionEvent ae) {
int a,b;
Integer op;
if(ae.getSource()==addition){
a= Integer.valueOf(input1.getText());
b= Integer.valueOf(input2.getText());
op=a+b;
result.setText(op.toString());
}
if(ae.getSource()==subtraction){
a= Integer.valueOf(input1.getText());
b= Integer.valueOf(input2.getText());
op=a-b;
result.setText(op.toString());
}
if(ae.getSource()==multiplication){
a= Integer.valueOf(input1.getText());
b= Integer.valueOf(input2.getText());
op=a*b;
result.setText(op.toString());
}
if(ae.getSource()==division){
a= Integer.valueOf(input1.getText());
b= Integer.valueOf(input2.getText());
op=a/b;
result.setText(op.toString());
}

}

}
