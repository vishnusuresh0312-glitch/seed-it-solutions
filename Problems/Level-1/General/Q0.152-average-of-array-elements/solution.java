/**
 * Problem: Q0.152 - Average of Array Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     
          int n=sc.nextInt();
          long sum=0;

          for(int i=0;i<n;i++)
          {
            long num =sc.nextInt();
            sum+=num;
          }

          long average=sum/n;

          System.out.println(average);
          sc.close();
    }
}
