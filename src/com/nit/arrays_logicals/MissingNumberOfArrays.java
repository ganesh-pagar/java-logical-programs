package com.nit.arrays_logicals;

public class MissingNumberOfArrays 
{
public static void main(String[] args)
{
int[] array = {1, 2, 4, 5, 6}; 
int missingNumber = findMissingNumber(array);
System.out.println("Missing no of arrays: " + missingNumber);
}
public static int findMissingNumber(int[] array)
{
int n = array.length + 1; 
int totalSum = n * (n + 1) / 2;
int arraySum = 0;
for (int num : array)
{
	arraySum += num;
}
return totalSum - arraySum;
}
}
