package HomeTaskIncapLMS;

public class University {
    private String nameUn;
    private String location;
    private int foundindate;
    private int numOfStudents;

    public String getNameUn(){
        return nameUn;
    }
    public String getLocation(){
        return location;
    }
    public int getFoundindate(){
        return foundindate;
    }
    public int getNumOfStudents(){
        return numOfStudents;
    }
    public void setNameUn(String nameUn){
        this.nameUn=nameUn;
    }

    public void setLocation(String location){
        this.location=location;
    }
    public void setFoundindate(int foundindate){
        this.foundindate=foundindate;
    }public void setNumOfStudents(int numOfStudents){
        this.numOfStudents=numOfStudents;
    }

    public void getInfo1(){
        System.out.println(
                "University name: "+nameUn+"\n"+
                "Location: "+location+"\n"+
                "Found in date: "+foundindate+" year"+"\n"+
                "Number of Students: "+numOfStudents);
    }


}
