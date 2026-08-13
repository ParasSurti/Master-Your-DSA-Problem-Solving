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
        if(pro.length() <= num)
        {
            if((num >= 1 && num <= 100) && (pro.length() <= 50))
            {
                ICPC balloon = new ICPC(pro);
//            System.out.println(balloon.totalballoon(num,pro,0,0));
                System.out.println(balloon.sum);
            }
            else System.out.println("Number should be between 1 to 100 && String Length should be under 50");
        }
        else System.out.println("Enter proper String Input!!!");
    }
}

