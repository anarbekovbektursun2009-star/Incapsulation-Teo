package incapsTeoTask2;

import java.util.Arrays;

public class Student {
    private String name;
   private String surName;
   private int age;
   private String[] courses;

    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getSurName() {
        return surName;
    }
    public void setSurName(String SurName){
        this.surName=SurName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    public void All(){
        System.out.println("Name: "+name+"\n"
        +"Surname: "+surName
        +"\n"+"Age: "+age
        +"\n"+"Courses: "+ Arrays.toString(courses));
    }

}
