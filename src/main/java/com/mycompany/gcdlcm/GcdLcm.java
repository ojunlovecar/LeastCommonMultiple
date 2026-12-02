/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gcdlcm;

import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class GcdLcm 
{
    // 最大公約数を出力
    public static int gcd(int a,int b)
    {
        while(b!=0)
        {
            int swap=a%b;
            a=b;
            b=swap;
        }
        
        return a;
    }
    
    // 最小公倍数を出力
    public static int lcm(int a,int b)
    {
        if(a==0 || b==0)
        {
            return 0;
        }
        
        //オーバーフロー対策で、左から順に計算せず、aとgcd(a,b)*bに分けた。
        return a/gcd(a,b)*b;  
    }
    
     // 自然数(1以上の整数)かどうかを判定
    public static boolean isNaturalNumber(int n)
    {
        return n >= 1;
    }

    // 自然数が入力されるまで繰り返し入力を求める
    public static int readNaturalNumber(Scanner sc, String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            String line = sc.nextLine().trim();

            try
            {
                int n = Integer.parseInt(line);

                if (isNaturalNumber(n))
                {
                    return n;
                }
                System.out.println("自然数(1以上の整数)を入力してください。");
            }
            catch (NumberFormatException e)
            {
                System.out.println("整数を入力してください。");
            }
        }
    }
    
    // 素数かどうかを判定
    public static boolean isPrime(int n)
    {
        if (n < 2 || n % 2 == 0)
        {
            // 1以下は素数ではない
            // 2以外の偶数は素数ではない
            return false;   
        }
        if (n == 2)
        {
            return true;    // 2は唯一の偶数の素数
        }

        // 3から√nまで、奇数だけで割ってみる
        for (int i = 3; i <= n / i; i += 2)
        {
            if (n % i == 0)
            {
                return false;
            }
        }
        return true;
    }
}
