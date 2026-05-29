public class BunaMaker extends Human
        implements Coffee {

    private String skill;

    public BunaMaker(String name,
                     int age,
                     String bunaPlace,
                     String skill) {

        super(name, age, bunaPlace);
        this.skill = skill;
    }

    public String getSkill() { return skill; }

    public void setSkill(String skill) {
        if (skill != null && !skill.isEmpty()) {
            this.skill = skill;
        }
    }

    @Override
    public void prepareCoffee() {
        System.out.println(getName()
                + " is preparing coffee using skill: "
                + skill);
    }

    @Override
    public void printInformation() {
        System.out.println("=== BunaMaker Information ===");
        super.printMereja();
        System.out.println("Skill     : " + skill);
    }
}