public class Main {

    static void main() {
// Bij voorbaat sorry; ik heb absoluut geen verstand van Pokémon en heb veel moeten googlen... Dit is geen realistische weergave van Pokémon :')

        ElectricType pikachu = new ElectricType("Pikachu", 6, 600, 300, "Pika pika", 4, 3);
        ElectricType Magneton = new ElectricType("Magneton", 9, 900, 900, "Dddddddddrrrr Ping", 18, 6);

        FireType charmander = new FireType("Charmander", 9, 700, 900, "Char char ofzo", 2, 17);
        FireType magmar = new FireType("Magmar", 20, 1800, 5000, "Magmar ofzo", 4, 105);

        WaterType psyduck = new WaterType("Psyduck", 3, 150, 100, "Quack");
        WaterType magikarp = new WaterType("Magikarp", 13, 10, 5, "Blub");

        GrassType bellsprout = new GrassType("Bellsprout", 4, 200, 150, "*Silence*", 3, 5);
        GrassType exeggcute = new GrassType("Exeggcute", 500, 20000, 9001, "Krak", 10000, 48);

        System.out.println(pikachu.getName() + " enters the stadium!");
        pikachu.tackle();
        pikachu.makeSound();
        pikachu.boltStrike();
        pikachu.electroweb();
        pikachu.thunderSplit();

        System.out.println();
        System.out.println(magmar.getName() + " is ready for combat!");
        magmar.fireBlast();
        magmar.tackle();
        magmar.flameCharge();

        System.out.println();
        System.out.println(magikarp.getName() + " is swimming around aimlessly.");
        magikarp.levelUp();
        magikarp.dive();
        magikarp.waterSpout(18);

        System.out.println();
        System.out.println(bellsprout.getName() + ", I pick you!");
        bellsprout.poison(bellsprout.stacksOfPoison, bellsprout.poisonDamage);
        bellsprout.razorLeaf();
    }
}
