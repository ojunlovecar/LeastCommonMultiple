/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gcdlcm;

// import static com.mycompany.gcdlcm.GcdLcm.*;
import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class GcdLcmMain {

    public static void main(String[] args) 
    {
        try (Scanner sc = new Scanner(System.in))
        {
            int a = GcdLcm.readNaturalNumber(sc, "1‚Â–Ú‚Ì©‘R”: ");
            int b = GcdLcm.readNaturalNumber(sc, "2‚Â–Ú‚Ì©‘R”: ");

            System.out.println("Å‘åŒö–ñ”: " + GcdLcm.gcd(a, b));
            System.out.println("Å¬Œö”{”: " + GcdLcm.lcm(a, b));
            System.out.println(a + " ‚Í" + (GcdLcm.isPrime(a) ? "‘f”‚Å‚·" : "‘f”‚Å‚Í‚ ‚è‚Ü‚¹‚ñ"));
System.out.println(b + " ‚Í" + (GcdLcm.isPrime(b) ? "‘f”‚Å‚·" : "‘f”‚Å‚Í‚ ‚è‚Ü‚¹‚ñ"));
        }
    }

    static boolean isPrime(int n) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
