package HomeTaskIncapLMS;

public class Car {
    private String brand;
    private String model;
    private int year;
    private String colour;

    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
    public String getColour(){
        return colour;
    }



    public void setBrand(String brand){
        this.brand=brand;
    }

    public void setModel(String model){
        this.model=model;
    }
    public void setYear(int year){
        this.year=year;
    }public void setColour(String colour){
        this.colour=colour;
    }

    public void getInfo3(){
        System.out.println(
                "Brand: "+brand+"\n"+
                "Model: "+model+"\n"+
                "Year: "+year+"\n"+
                "Colour: "+colour);
    }
}
