/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gcdlcm;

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
        return a/(gcd(a,b)*b);  
    }
    
}
