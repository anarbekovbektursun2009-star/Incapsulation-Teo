package incapsTeoTask2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student students=new Student();
        Scanner scannerForNum=new Scanner(System.in);
        Scanner scannerForstrng=new Scanner(System.in);
        System.out.print("Name: ");
        students.setName(scannerForstrng.nextLine());
        System.out.print("Surname: ");
        students.setSurName(scannerForstrng.nextLine());
        System.out.print("Age: ");
        students.setAge(scannerForNum.nextInt());

        System.out.println("Courses: ");
        System.out.print("Course 1: ");
        String course1= scannerForstrng.nextLine();
        System.out.print("Course 2: ");
        String course2= scannerForstrng.nextLine();

        String[]courses={course2,course1};
        students.setCourses(courses);

        students.All();

    }


}
