package incapsTeoTask1;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        Rectangle rectangle=new Rectangle();
        System.out.print("Туурасы: ");
        rectangle.setTuurasy(scanner.nextInt());
        System.out.print("Бийиктиги: ");
        rectangle.setBiyiktigi(scanner.nextInt());


        System.out.println("Тик бурчтуктун аянты: "+rectangle.qwewerr());
    }
}