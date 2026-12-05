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
            a = readNaturalNumber(sc, "1‚Â–Ú‚Ì©‘R”:");
            b = readNaturalNumber(sc, "2‚Â–Ú‚Ì©‘R”: ");
            count=readNaturalNumber(sc, "Œö”{”‚Ì•\¦ŒÂ”:");
        }

        System.out.println();


        try 
        {
            System.out.println("Å‘åŒö–ñ”: " + gcd(a, b));
            System.out.println("Œö–ñ”: " + CommonDivisor(a, b));
            System.out.println("Å¬Œö”{”: " + lcm(a, b));
            System.out.println("Œö”{”: " + CommonMultiple(a, b, count) + " ...");
        } 
        catch (ArithmeticException e) 
        {
            System.out.println("Å¬Œö”{”: int ‚Ì”ÍˆÍ(" + Integer.MAX_VALUE + ")‚ğ’´‚¦‚é‚½‚ßŒvZ‚Å‚«‚Ü‚¹‚ñB");
        }
    }
}
