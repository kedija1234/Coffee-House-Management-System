public abstract class Human {

    private String name;
    private int age;
    private String bunaPlace;

    public Human(String name,
                 int age,
                 String bunaPlace) {
        this.name      = name;
        this.age       = age;
        this.bunaPlace = bunaPlace;
    }

    public String getName()       { return name; }
    public int getAge()           { return age; }
    public String getbunaPlace()  { return bunaPlace; }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        }
    }

    public void setbunaPlace(String bunaPlace) {
        if (bunaPlace != null && !bunaPlace.isEmpty()) {
            this.bunaPlace = bunaPlace;
        }
    }

    public void printMereja() {
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("BunaPlace : " + bunaPlace);
    }

    public abstract void printInformation();
}