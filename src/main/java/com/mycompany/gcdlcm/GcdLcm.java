/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gcdlcm;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author okjun
 */
public class GcdLcm 
{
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
            if (!sc.hasNextLine()) 
            {
                System.out.println("\n入力が終了しました。");
                System.exit(0);
            }
            String s = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(s);    //文字列型である自然数をint型に変換
                if (isNaturalNumber(n)) {
                    return n;
                }
            } catch (NumberFormatException e) 
            {
                // 整数として読み取れない場合は下で再入力を促す
            }
            System.out.println("自然数（1〜" + Integer.MAX_VALUE + " の整数）を入力してください。");
        }
    }
    
    // 最大公約数(独自版)を出力
    public static int originalGcd(int a,int b)
    {
        while(b!=0)
        {
            int swap=a%b;
            a=b;
            b=swap;
        }
        
        return a;
    }
    
    // 最小公倍数(独自版)を出力
    public static int originalLcm(int a,int b)
    {
        if(a==0 || b==0)
        {
            return 0;
        }
        
        //オーバーフロー対策で、左から順に計算せず、aとgcd(a,b)*bに分けた。
        return a/gcd(a,b)*b;  
    }
        
    /**
     * @return  最大公約数（BigIntegerクラスのgcd メソッドを利用）←既存関数を利用 */
    public static int gcd(int a, int b) {
        return BigInteger.valueOf(a).gcd(BigInteger.valueOf(b)).intValue();
    }

    // 最小公倍数。int の範囲を超える場合はArithmeticExceptionを表示
    //既存関数を利用
    public static int lcm(int a, int b) 
    {
        return Math.multiplyExact(a / gcd(a, b), b);
    }

    /** 公約数の表示 */
    public static List<Integer> CommonDivisor(int a, int b) {
        int g = gcd(a, b);
        List<Integer> result = new ArrayList<>();
        // i * i <= g だと int でオーバーフローするため、i <= g / i で判定する
        for (int i = 1; i <= g / i; i++) {
            if (g % i == 0) {
                result.add(i);
                if (i != g / i) {
                    result.add(g / i);
                }
            }
        }
        result.sort(null);
        return result;
    }

    /** 公倍数をsetcount個分表示。intの範囲を超える手前で打ち切る */
    public static List<Integer> CommonMultiple(int a, int b, int setcount) {
        int l = lcm(a, b);
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= setcount; i++) {
            try {
                result.add(Math.multiplyExact(l, i));
            } catch (ArithmeticException e) {
                break;
            }
        }
        return result;
    }
}
