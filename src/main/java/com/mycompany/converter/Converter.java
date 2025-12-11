/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.converter;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class Converter {

    public static void main(String[] args) {
        Scanner input=new Scanner (System.in);
        System.out.println("Lutfen km sayisini girin");
        double km=input.nextDouble();
        double metr=km*1000;
        System.out.println("metr versiyon:"+metr);
        
        
    }
}
