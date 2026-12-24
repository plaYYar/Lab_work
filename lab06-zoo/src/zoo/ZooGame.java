package zoo;

import zoo.animals.Eagle;
import zoo.animals.Elephant;
import zoo.animals.Goldfish;
import zoo.animals.Lion;
import zoo.animals.Penguin;
import zoo.core.Enclosure;
import zoo.core.Zoo;
import zoo.core.Zookeeper;
import zoo.model.Animal;
import zoo.model.Bird;
import zoo.model.Fish;
import zoo.model.Mammal;

/**
 * Запуск игры «Зоопарк»: заселяем вольеры, кормим животных, слушаем звуки.
 */
public class ZooGame {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Городской зоопарк");

        Enclosure savanna = new Enclosure("Саванна", 3);
        Enclosure aviary = new Enclosure("Птичник", 2);
        Enclosure aquarium = new Enclosure("Аквариум", 1);

        Lion lion = new Lion("Симба", 5);
        Elephant elephant = new Elephant("Дамбо", 8);
        Eagle eagle = new Eagle("Горыныч", 4);
        Penguin penguin = new Penguin("Пингвинчик", 2);
        Goldfish fish = new Goldfish("Немо", 1);

        savanna.addAnimal(lion);
        savanna.addAnimal(elephant);
        aviary.addAnimal(eagle);
        aviary.addAnimal(penguin);
        aquarium.addAnimal(fish);

        zoo.addEnclosure(savanna);
        zoo.addEnclosure(aviary);
        zoo.addEnclosure(aquarium);
        zoo.printReport();

        System.out.println("\n--- Особенности классов ---");
        Mammal mammal = lion;
        Bird bird = eagle;
        Fish fishRef = fish;
        System.out.println(mammal.getName() + ": " + mammal.getBloodType()
                + ", шерсть — " + mammal.getFurColor());
        System.out.println(bird.getName() + ": размах крыльев " + bird.getWingspanCm()
                + " см, умеет летать: " + bird.canFly());
        System.out.println(fishRef.getName() + ": пресноводная рыба: "
                + fishRef.isFreshwater() + ", перемещается: " + fishRef.howItMoves());

        Zookeeper keeper = new Zookeeper("Алексей");

        System.out.println("\n--- Кормление ---");
        keeper.feed(lion, "мясо");
        keeper.feed(lion, "трава"); // лев это есть не станет
        keeper.feed(penguin, "рыба");
        keeper.feed(fish, "корм для рыб");

        System.out.println("\n--- Звуки и движение ---");
        keeper.listenTo(lion);
        keeper.listenTo(eagle);
        keeper.watchMovement(penguin);
        keeper.watchMovement(fish);

        System.out.println("\n--- Сводка ---");
        int hungry = 0;
        for (Animal animal : zoo.getAllAnimals()) {
            if (animal.isHungry()) {
                hungry++;
                System.out.println("Голоден: " + animal.getName());
            }
        }
        if (hungry == 0) {
            System.out.println("Все животные сыты!");
        }
    }
}
