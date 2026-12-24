package lab05;

public class CompositionAggregationDemo {
    public static void main(String[] args) {
        // Автомобили создаются самостоятельно (вне гаража).
        Car lada = new Car("Лада Веста", "1.8i", 122);
        Car toyota = new Car("Toyota Camry", "2.5", 200);

        // Композиция: двигатель создан внутри автомобиля и принадлежит только ему.
        System.out.println("Двигатель Лады: " + lada.getEngine());

        // Агрегация: гараж получает уже готовые автомобили и лишь хранит ссылки на них.
        Garage central = new Garage("Центральный");
        central.add(lada);
        central.add(toyota);
        central.printInfo();

        lada.start();

        // Автомобиль уезжает из гаража — он и его двигатель не уничтожаются,
        // их можно использовать дальше и поместить в другой гараж.
        central.remove(lada);
        Garage north = new Garage("Северный");
        north.add(lada);
        System.out.println("Лада Веста переехала в гараж «Северный»; "
                + "автомобиль и его двигатель продолжили существовать.");
        north.printInfo();
    }
}
