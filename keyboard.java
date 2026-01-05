/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec3_variable;

import java.util.Scanner;

/**
 *
 * @author phucp
 */
public class keyboard {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("vui long nhap ho ten day du cua ban : ");
        String s = scanner.nextLine();
        System.out.println("ma so sinh vien cua ban");
        int mssv = scanner.nextInt();
        scanner.nextLine();
        System.out.println(" dia chi nha ");
        String hometown = scanner.nextLine();
        System.out.println("gpa");
        float gpa = scanner.nextFloat();
        scanner.nextLine();
        System.out.println(" mayjor ");
        String mayjor = scanner.nextLine();
        System.out.println("scholarship");
        boolean scholarship = scanner.nextBoolean();

        System.out.println(" Ho ten : " + s + " \nmssv : " + mssv + "\ndiachi : " + hometown + "\ngpa : " + gpa + "\nmayjor :" + mayjor + "\nscholarship" + scholarship);
        scanner.close();

    }

}
