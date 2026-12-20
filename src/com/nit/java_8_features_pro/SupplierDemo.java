package com.nit.java_8_features_pro;

import java.util.function.Supplier;
public class SupplierDemo 
{
    public static void main(String[] args) 
    {
        Supplier<String> messageSupplier = () ->"welcome to java #";

        System.out.println(messageSupplier.get());
    }
}