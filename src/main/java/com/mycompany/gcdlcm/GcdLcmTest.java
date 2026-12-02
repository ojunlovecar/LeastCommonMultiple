/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gcdlcm;

import java.util.Random;
import java.math.BigInteger;
/**
 *
 * @author okjun
 */
public class GcdLcmTest 
{
    // 基準となるGCD(標準ライブラリ)
    static BigInteger refGcd(int a, int b)
    {
        return BigInteger.valueOf(a).gcd(BigInteger.valueOf(b));
    }

    // 基準となるLCM(BigIntegerで組み立て。オーバーフローしない)
    static BigInteger refLcm(int a, int b)
    {
        BigInteger x = BigInteger.valueOf(a);
        BigInteger y = BigInteger.valueOf(b);
        return x.multiply(y).divide(x.gcd(y));
    }

    // 基準となる素数判定(確率的だが、certainty=50なら誤判定は実用上ない)
    static boolean refIsPrime(int n)
    {
        return BigInteger.valueOf(n).isProbablePrime(50);
    }

    // GCD / LCM を比較
    static void checkGcdLcm(int a, int b)
    {
        // gcd
        if (!BigInteger.valueOf(GcdLcm.gcd(a, b)).equals(refGcd(a, b)))
        {
            System.out.println("gcd不一致: a=" + a + ", b=" + b
                + " 自作=" + GcdLcm.gcd(a, b) + " 基準=" + refGcd(a, b));
            gcdNg++;
        }

        // lcm(結果がintに収まらない場合はオーバーフローするので比較しない)
        BigInteger expected = refLcm(a, b);
        if (expected.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0)
        {
            lcmSkip++;
            return;
        }
        if (!BigInteger.valueOf(GcdLcm.lcm(a, b)).equals(expected))
        {
            System.out.println("lcm不一致: a=" + a + ", b=" + b
                + " 自作=" + GcdLcm.lcm(a, b) + " 基準=" + expected);
            lcmNg++;
        }
    }

    static int gcdNg = 0;
    static int lcmNg = 0;
    static int lcmSkip = 0;
    static int primeNg = 0;

    public static void main(String[] args)
    {
        // 1) 1～500の全ての組み合わせ
        for (int a = 1; a <= 500; a++)
        {
            for (int b = 1; b <= 500; b++)
            {
                checkGcdLcm(a, b);
            }
        }

        // 2) ランダムな大きい値(seed固定で毎回同じ結果)
        Random rnd = new Random(12345);
        for (int i = 0; i < 100000; i++)
        {
            int a = rnd.nextInt(Integer.MAX_VALUE) + 1;  // 1～int最大値
            int b = rnd.nextInt(Integer.MAX_VALUE) + 1;
            checkGcdLcm(a, b);
        }

        // 3) 素数判定: 1～100000の全て
        for (int n = 1; n <= 100000; n++)
        {
            if (GcdLcmMain.isPrime(n) != refIsPrime(n))
            {
                System.out.println("isPrime不一致: n=" + n);
                primeNg++;
            }
        }

        // 4) 素数判定: 大きい値とランダムな値
        int[] special = { 2147483647, 2147483629, 2147483646, 1000000007, 1000000011 };
        for (int n : special)
        {
            if (GcdLcmMain.isPrime(n) != refIsPrime(n))
            {
                System.out.println("isPrime不一致: n=" + n);
                primeNg++;
            }
        }
        for (int i = 0; i < 20000; i++)
        {
            int n = rnd.nextInt(Integer.MAX_VALUE) + 1;
            if (GcdLcmMain.isPrime(n) != refIsPrime(n))
            {
                System.out.println("isPrime不一致: n=" + n);
                primeNg++;
            }
        }

        System.out.println("---- 結果 ----");
        System.out.println("gcd 不一致: " + gcdNg + " 件");
        System.out.println("lcm 不一致: " + lcmNg + " 件(intに収まらず比較対象外: " + lcmSkip + " 件)");
        System.out.println("isPrime 不一致: " + primeNg + " 件");
    }
}
