import java.util.Objects;

public class WaterType extends Pokemon {

    private int spout;
    private int dive = super.getLevel() + doDamage(1, 6);


    public WaterType(String name, int level, int hitPoints, int experiencePoints, String sound) {
        super(name, level, hitPoints, experiencePoints, sound);
        super.setType("Water");
    }

    @Override
    public void levelUp() {
        System.out.print(super.getName() + " evolves into ");
        if (Objects.equals(super.getName(), "Magikarp")) {
            super.setName("Gyarados");
            super.setType("Atrocious Pokémon");
            super.setLevel(super.getLevel() + 1);
            System.out.println("Gyarados. It has become an " + super.getType() + ".");

        } else {
            super.setName("Golduck");
            super.setType("Duck Pokémon");
            super.setLevel(super.getLevel() + 1);
            System.out.println("Golduck. It stayed a " + super.getType() + ".");
        }
        System.out.println("It is now level " + getLevel() + "!");
    }

    public void dive() {
        System.out.println(super.getName() + " dives " + dive + " meters underwater.");
    }

    private int getSpout() {
        if (Objects.equals(super.getName(), "Gyarados") || Objects.equals(super.getName(), "Golduck")) {
            int spout = super.getLevel() * 3;
            System.out.println(super.getName() + " gets " + doDamage(1, 3) * spout + " points of spout.");
        } else {
            int spout = super.getLevel();
            System.out.println(super.getName() + " gets " + doDamage(1, 3) * spout + " points of spout.");
        }
        return spout;
    }

    public void waterSpout(int spout) {
        System.out.println(super.getName() + " deals " + (getSpout() + spout + doDamage(1, 3) * getLevel()) + " points of damage.");
    }

    public int getDive() {
        return dive;
    }

    public void setDive(int dive) {
        this.dive = dive;
    }
}