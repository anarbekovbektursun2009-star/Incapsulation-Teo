package HomeTaskIncapLMS;

public class Person {
    private String fullName;
    private int age;
    private String job;
    private int phone;

    public String getFullName(){
        return fullName;
    }
    private int getAge(){
        return age;
    }
    public String getJob(){
        return job;
    }
    public int getPhone(){
        return phone;
    }


    public void setFullName(String fullName){
        this.fullName=fullName;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setJob(String job){
        this.job=job;
    }
    public void setPhone(int phone){
        this.phone=phone;
    }

    public void getInfo4(){
        System.out.println(
                "Name: "+fullName+"\n"+
                "Age: "+age+"\n"+
                "Job: "+job+"\n"+
                "Phone: "+phone);
    }
}
