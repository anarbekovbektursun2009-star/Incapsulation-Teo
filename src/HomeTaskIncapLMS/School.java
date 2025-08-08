package HomeTaskIncapLMS;

public class School {
    private String nameSc;
    private String city;
    private int foundedYear;
    private int numofteachers;

    public String getNameSc(){
        return nameSc;
    }
    public String getCity(){
        return city;
    }
    public int getFoundedYear(){
        return foundedYear;
    }
    public int getNumofteachers(){
        return numofteachers;
    }
    public void setNameSc(String nameSc){
        this.nameSc=nameSc;
    }

    public void setCity(String city){
        this.city=city;
    }
    public void setFoundedYear(int foundedYear){
        this.foundedYear=foundedYear;
    }
    public void setNumofteachers(int numofteachers){
        this.numofteachers=numofteachers;
    }

    public void getInfo2(){
        System.out.println("Name School: "+nameSc+"\n"+
                "City: "+city+"\n"+
                "Found Year: "+foundedYear+"\n"+
                "Number of Teachers: "+numofteachers);
    }
}
