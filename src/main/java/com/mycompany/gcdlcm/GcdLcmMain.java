/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gcdlcm;

// import static com.mycompany.gcdlcm.GcdLcm.*;
import static com.mycompany.gcdlcm.GcdLcm.*;
import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class GcdLcmMain {

    public static void main(String[] args) 
    {
        int a;
        int b;
        int count;
        
        try (Scanner sc = new Scanner(System.in)) {
            a = readNaturalNumber(sc, "1つ目の自然数を入力してください: ");
            b = readNaturalNumber(sc, "2つ目の自然数を入力してください: ");
            count=readNaturalNumber(sc, "公倍数の表示個数を入力してください。: ");
        }

        System.out.println();


        try 
        {
            System.out.println("最大公約数: " + gcd(a, b));
            System.out.println("公約数    : " + commonDivisor(a, b));
            System.out.println("最小公倍数: " + lcm(a, b));
            System.out.println("公倍数    : " + commonMultiples(a, b, count) + " ...");
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("最小公倍数: int の範囲（" + Integer.MAX_VALUE + "）を超えるため計算できません。");
        }
    }
}
