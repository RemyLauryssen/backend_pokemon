public class ElectricType extends Pokemon {

    private int bolts;
    private int sparks;

    public ElectricType(String name, int level, int hitPoints, int experiencePoints, String sound, int bolts, int sparks) {
        super(name, level, hitPoints, experiencePoints, sound);
        super.setType("Electric");
        this.bolts = bolts;
        this.sparks = sparks;
    }

    public int thunderSplit() {
        int min = 1;
        int max = 6;
        int range = (max - min) + 1;

        int splits = (int) Math.floor(Math.random() * range) + min;

        System.out.println(super.getName() + " uses Thunder Split. It splits into " + splits + " thunderbolts that deal " + doDamage(9, 16) * (super.getLevel() + splits) + " damage.");
        return splits;
    }

    public void boltStrike() {
        System.out.println(super.getName() + "uses Bolt Strike. It deals " + bolts * doDamage(1, super.getLevel()) + " points of damage.");
    }

    public void electroweb() {
        System.out.println(super.getName() + " uses Electroweb with " + super.getLevel() * sparks + " sparks and does " + sparks * doDamage(16, 25) + " points of damage.");
    }

    @Override
    public void levelUp() {
        System.out.println(super.getName() + " does not have enough experience for a level-up.");
    }

    public int getBolts() {
        return bolts;
    }

    public void setBolts(int bolts) {
        this.bolts = bolts;
    }
}
