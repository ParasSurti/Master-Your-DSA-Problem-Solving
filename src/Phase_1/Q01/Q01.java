//Codeforces:- https://codeforces.com/problemset/problem/1703/B
package Phase_1.Q01;

import java.util.Scanner;

public class Q01
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the Total number of Problem Solved by Group : ");
        int num = input.nextInt();

        System.out.print("Enter the Problem the Group Solved : ");
        String pro = input.next();


        if((num >= 1 && num <= 100) && (pro.length() <= 50))
        {
            ICPC balloon = new ICPC(pro);
            System.out.println(balloon.sum);
        }
        else System.out.println("Number should be between 1 to 100 && String Length should be under 50");

    }
}
/*
Q01 — ICPC Balloons

Rating: 800
Pattern: Previous occurrence / Frequency counting
My approach: Recursion + backward search
Time: O(n²)
Space: O(n)

Key observation:
First occurrence costs 2 balloons.
Every later occurrence costs 1.

Why my approach works:
For each character, I search all previous characters to determine
whether this is its first occurrence.
*/
