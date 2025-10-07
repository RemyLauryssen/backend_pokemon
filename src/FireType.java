public class FireType extends Pokemon {

    private int burnDamage;
    private int fireShield;

    public FireType(String name, int level, int hitPoints, int experiencePoints, String sound, int burnDamage, int fireShield) {
        super(name, level, hitPoints, experiencePoints, sound);
        super.setType("Fire");
        this.burnDamage = burnDamage;
        this.fireShield = fireShield;
    }

    @Override
    public void levelUp() {
        System.out.println(super.getName() + " levels up.");
    }

    public void fireBlast() {
        System.out.println(super.getName() + " uses Fireblast. It deals " + getLevel() * doDamage(1, 6) + " points of damage. It also burns the target for " + super.getLevel() * burnDamage + " hitpoints.");
    }

    public void flameCharge() {
        System.out.println(super.getName() + " uses Flame Charge to protect itself from " + fireShield + " damage.");
    }

    public int getBurnDamage() {
        return burnDamage;
    }

    public void setBurnDamage(int burnDamage) {
        this.burnDamage = burnDamage;
    }
}
