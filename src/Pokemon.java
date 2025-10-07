public abstract class Pokemon {
    private String name;
    private int level;
    public int hitPoints;
    private int experiencePoints;
    private String type;
    public String sound;

    public Pokemon(String name, int level, int hitPoints, int experiencePoints, String sound) {
        this.name = name;
        this.level = level;
        this.hitPoints = hitPoints;
        this.experiencePoints = experiencePoints;
        this.sound = sound;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void setExperiencePoints() {
        this.experiencePoints = experiencePoints;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int doDamage(int min, int max) {
        int range = (max - min) + 1;
        int damage = (int) Math.floor(Math.random() * range) + min;
        return damage;
    }

    public void tackle() {
        System.out.println(name + " uses Tackle. It deals " + getLevel() * doDamage(1, 8) + " points of damage.");
    }

    public void makeSound() {
        System.out.println(sound + "!");
    }

    public abstract void levelUp();
}