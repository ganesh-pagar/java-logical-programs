package com.nit.arrays_logicals;

public class  SumOfArrays 
{
public static void main(String[] args) 
{
String[] array = {"python","56","AI"};

int sum = sumIntegers(array);
System.out.println("Sum of integers in the array: " + sum);
}
public static int sumIntegers(String[] array)
{ 
	int sum = 0;
for (String element : array)
{
	try 
	{
int num = Integer.parseInt(element);
sum += num;
} 
	catch (NumberFormatException e) {
}
}
return sum;
}
}

