package CHAPTER02;

// EXERCISE 01:

import java.util.Scanner;

class Subject{
    int max = 100;
    int obtd;
}

public class q4_practices {
    public static void main(String[] args){
        Subject s1 = new Subject();
        System.out.println("enter math marks :");
        Scanner scn = new Scanner(System.in);
        s1.obtd = scn.nextInt();
        Subject s2 = new Subject();
        System.out.println("enter english marks :");
        s2.obtd = scn.nextInt();
        Subject s3 = new Subject();
        System.out.println("enter hindi marks :");
        s3.obtd = scn.nextInt();
        Subject s4 = new Subject();
        System.out.println("enter sanskrit marks :");
        s4.obtd = scn.nextInt();
        Subject s5 = new Subject();
        System.out.println("enter science marks :");
        s5.obtd = scn.nextInt();
        int tobtd = (s1.obtd)+(s2.obtd)+(s3.obtd)+(s4.obtd)+(s5.obtd);
        int per = (tobtd*100/500);
        System.out.println("Percentage obtained " +per);
    }
}
