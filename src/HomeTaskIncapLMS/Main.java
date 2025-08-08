package HomeTaskIncapLMS;

public class Main {
    public static void main(String[] args) {
        University university4=new University();

        University university1=new University();
        university1.setNameUn("Oxford");
        university1.setLocation("GreatBritain, Oxford");
        university1.setFoundindate(1095);
        university1.setNumOfStudents(20000);

        University university2 =new University();
        university2.setNameUn("Manas");
        university2.setLocation("KGZ, Bishkek");
        university2.setFoundindate(1997);
        university2.setNumOfStudents(5000);

        University university3 =new University();
        university3.setNameUn("GYGYGYG");
        university3.setLocation("GreatBritain, Oxford");
        university3.setFoundindate(1095);
        university3.setNumOfStudents(20000);

        School school0=new School();
        School school1=new School();
        school1.setNameSc("N 86");
        school1.setCity("Kalys-Ordo");
        school1.setFoundedYear(2018);
        school1.setNumofteachers(50);

        School school2 =new School();
        school2.setNameSc("N 86");
        school2.setCity("Kalys-Ordo");
        school2.setFoundedYear(2018);
        school2.setNumofteachers(50);

        School school3 =new School();
        school3.setNameSc("N 86");
        school3.setCity("Kalys-Ordo");
        school3.setFoundedYear(2018);
        school3.setNumofteachers(50);

        Car car0=new Car();
        Car car1=new Car();
        car1.setBrand("BMW");
        car1.setModel("X5");
        car1.setYear(2023);
        car1.setColour("Black");


        Car car2 =new Car();
        car2.setBrand("Jeep");
        car2.setModel("Compass");
        car2.setYear(2006);
        car2.setColour("Red");


        Car car3 =new Car();
        car3.setBrand("Toyota");
        car3.setModel("RAV4");
        car3.setYear(1994);
        car3.setColour("White");

        Person person0=new Person();
        Person person1=new Person();
        person1.setFullName("BEKA A.D");
        person1.setAge(15);
        person1.setJob("Not");
        person1.setPhone(50795307);

        Person person2 =new Person();
        person2.setFullName("WOU");
        person2.setAge(89);
        person2.setJob("Doctor");
        person2.setPhone(0000000);

        Person person3 =new Person();
        person3.setFullName("CT");
        person3.setAge(23);
        person3.setJob("Not");
        person3.setPhone(123456);


        University [] universitys={university4,university1,university2,university3};

        School [] schools={school0,school1,school2,school3};

        Car [] cars={car0,car1,car2,car3};

        Person [] people={person0,person1,person2,person3};
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Universites ");
        for (int i = 1; i <universitys.length; i++) {
            System.out.println("University "+i);
            universitys[i].getInfo1();
            System.out.println("-----------------------------");
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Schools ");
        for (int sc=1; sc<schools.length; sc++){
            System.out.println("School "+sc);
            schools[sc].getInfo2();
            System.out.println("-----------------------------");
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Cars ");
        for (int ca = 1; ca <cars.length ; ca++) {
            System.out.println("Car "+ca);
            cars[ca].getInfo3();
            System.out.println("-----------------------------");

        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Peoples ");
        for (int pe = 1; pe <people.length; pe++) {
            System.out.println("Person "+pe);
            people[pe].getInfo4();
            System.out.println("-----------------------------");
        }

    }
}
