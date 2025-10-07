public class GrassType extends Pokemon {

    int stacksOfPoison;
    int poisonDamage;

    public GrassType(String name, int level, int hitPoints, int experiencePoints, String sound, int stacksOfPoison, int poisonDamage) {
        super(name, level, hitPoints, experiencePoints, sound);
        super.setType("Grass");
        this.stacksOfPoison = stacksOfPoison;
        this.poisonDamage = poisonDamage;
    }

    @Override
    public void levelUp() {
        System.out.println(super.getName() + " does not have enough experience for a level-up.");
    }

    public void poison(int stacksOfPoison, int poisonDamage) {
        System.out.println(super.getName() + " deals " + stacksOfPoison + poisonDamage / doDamage(1, 3) + " points of poison damage.");
    }

    public void razorLeaf() {
        System.out.println(super.getName() + " uses Razor Leaf, which deals " + doDamage((super.getLevel() + 5), (super.getLevel() * 10)) + " points of damage.");
    }

    public int getStacksOfPoison() {
        return stacksOfPoison;
    }

    public void setStacksOfPoison(int stacksOfPoison) {
        this.stacksOfPoison = stacksOfPoison;
    }
}
