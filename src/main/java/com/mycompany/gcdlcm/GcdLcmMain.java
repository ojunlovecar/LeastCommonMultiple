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
            a = readNaturalNumber(sc, "1つ目の自然数:");
            b = readNaturalNumber(sc, "2つ目の自然数: ");
            count=readNaturalNumber(sc, "公倍数の表示個数:");
        }

        System.out.println();


        try 
        {
            System.out.println("最大公約数(独自)"+originalGcd(a,b));
            System.out.println("最大公約数(既存):" + gcd(a, b));
            System.out.println("公約数: " + CommonDivisor(a, b));
            System.out.println("最小公倍数(独自):"+originalLcm(a,b));
            System.out.println("最小公倍数(既存):" + lcm(a, b));
            System.out.println("公倍数: " + CommonMultiple(a, b, count) + " ...");
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("最小公倍数: int の範囲(" + Integer.MAX_VALUE + ")を超えるため計算できません。");
        }
    }
}
