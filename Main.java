import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №2 - ВАРИАНТ 3");

        System.out.println("\nЗАДАНИЕ 1.3. ИМЕНА ");
        Name name1 = readName("Введите имя первого человека");
        Name name2 = readName("Введите имя второго человека");
        Name name3 = readName("Введите имя третьего человека");
        System.out.println("\nРезультат:");
        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);

        System.out.println("\nЗАДАНИЕ 2.2. ЧЕЛОВЕК С ИМЕНЕМ");

        System.out.println("Введите рост первого человека:");
        Person person1 = new Person(name1, readInt("Рост: ", 1, 300));

        System.out.println("Введите рост второго человека:");
        Person person2 = new Person(name2, readInt("Рост: ", 1, 300));

        System.out.println("Введите рост третьего человека:");
        Person person3 = new Person(name3, readInt("Рост: ", 1, 300));

        System.out.println("\nРезультат:");
        System.out.println(person1);
        System.out.println(person2);
        System.out.println(person3);

        System.out.println("\nЗАДАНИЕ 2.3. ЧЕЛОВЕК С РОДИТЕЛЕМ");
        System.out.println("Введите данные отца:");
        Person father = readPersonWithoutFather("Отец");
        System.out.println("Введите данные сына:");
        Person son = readPersonWithFather("Сын", father);
        System.out.println("Введите данные внука:");
        Person grandson = readPersonWithFather("Внук", son);
        System.out.println("\nРезультат:");
        System.out.println(father);
        System.out.println(son);
        System.out.println(grandson);

        System.out.println("\nЗАДАНИЕ 3.3. ГОРОДА");
        int cityCount = readInt("Введите количество городов: ", 1, 100);
        List<City> cities = new ArrayList<>();
        for (int i = 0; i < cityCount; i++) {
            String cityName = readNonEmpty("Название города №" + (i + 1) + ": ");
            cities.add(new City(cityName));
        }
        int routeCount = readInt("Введите количество маршрутов: ", 0, 1000);
        for (int i = 0; i < routeCount; i++) {
            System.out.println("\nМаршрут №" + (i + 1));
            printCities(cities);
            int from = readInt("Номер города отправления: ", 1, cityCount) - 1;
            int to = readInt("Номер города назначения: ", 1, cityCount) - 1;
            int cost = readInt("Стоимость пути: ", 0, Integer.MAX_VALUE);
            cities.get(from).addRoute(cities.get(to), cost);
        }
        System.out.println("\nСписок городов и маршрутов:");
        for (City city : cities) {
            System.out.println(city);
        }

        System.out.println("\nЗАДАНИЕ 4.5. СОЗДАНИЕ ИМЁН");
        System.out.println("Имя №1 — только личное имя:");
        Name createdName1 = new Name(readNonEmpty("Личное имя: "));
        System.out.println("Имя №2 — личное имя и фамилия:");
        Name createdName2 = new Name(
                readNonEmpty("Личное имя: "),
                readNonEmpty("Фамилия: "));
        System.out.println("Имя №3 — личное имя, отчество и фамилия:");
        Name createdName3 = new Name(
                readNonEmpty("Личное имя: "),
                readNonEmpty("Отчество: "),
                readNonEmpty("Фамилия: "));
        System.out.println("\nРезультат:");
        System.out.println(createdName1);
        System.out.println(createdName2);
        System.out.println(createdName3);

        System.out.println("\nЗАДАНИЕ 4.6. СОЗДАНИЕ ЧЕЛОВЕКА");
        System.out.println("Введите данные первого человека:");
        Person lev = new Person(readNonEmpty("Имя: "), readInt("Рост: ", 1, 300));

        System.out.println("\nВведите данные второго человека:");
        Name sergeyName = readName("Введите ФИО второго человека");
        Person sergey = new Person(sergeyName, readInt("Рост: ", 1, 300), lev);

        System.out.println("\nВведите данные третьего человека:");
        Person alexander = new Person(
                readNonEmpty("Имя: "),
                readInt("Рост: ", 1, 300),
                sergey);

        System.out.println("\nРезультат:");
        System.out.println(lev);
        System.out.println(sergey);
        System.out.println(alexander);

        System.out.println("\nЗАДАНИЕ 5.2. КОТ МЯУКАЕТ");
        Cat cat = new Cat(readNonEmpty("Введите имя кота: "));
        System.out.println(cat);
        cat.meow();
        int meowCount = readInt("Сколько раз кот должен мяукнуть? ", 1, 100);
        cat.meow(meowCount);

        System.out.println("\nВсе задания выполнены.");
    }

    private static Name readName(String title) {
        System.out.println(title + ":");
        String surname = readOptional("Фамилия: ");
        String firstName = readNonEmpty("Личное имя: ");
        String patronymic = readOptional("Отчество: ");
        return new Name(firstName, patronymic, surname);
    }

    private static Person readPersonWithoutFather(String title) {
        System.out.println(title + ":");
        Name name = readName("Введите ФИО");
        int height = readInt("Рост в сантиметрах: ", 1, 300);
        return new Person(name, height);
    }

    private static Person readPersonWithFather(String title, Person father) {
        System.out.println(title + ":");
        String firstName = readNonEmpty("Личное имя: ");
        int height = readInt("Рост в сантиметрах: ", 1, 300);
        return new Person(firstName, height, father);
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Поле не должно быть пустым. Повторите ввод.");
        }
    }

    private static String readOptional(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : value;
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(value);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Введите число от " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо ввести целое число.");
            }
        }
    }

    private static void printCities(List<City> cities) {
        for (int i = 0; i < cities.size(); i++) {
            System.out.println((i + 1) + " — " + cities.get(i).getName());
        }
    }
}

class Name {
    private String firstName;
    private String patronymic;
    private String surname;

    public Name(String firstName) {
        this(firstName, null, null);
    }

    public Name(String firstName, String surname) {
        this(firstName, null, surname);
    }

    public Name(String firstName, String patronymic, String surname) {
        this.firstName = normalize(firstName);
        this.patronymic = normalize(patronymic);
        this.surname = normalize(surname);
        if (this.firstName == null) {
            throw new IllegalArgumentException("Личное имя обязательно.");
        }
    }

    private static String normalize(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public String getSurname() {
        return surname;
    }

    public void setPatronymicIfMissing(String value) {
        if (patronymic == null) {
            patronymic = normalize(value);
        }
    }

    public void setSurnameIfMissing(String value) {
        if (surname == null) {
            surname = normalize(value);
        }
    }

    public Name copy() {
        return new Name(firstName, patronymic, surname);
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (surname != null) parts.add(surname);
        if (firstName != null) parts.add(firstName);
        if (patronymic != null) parts.add(patronymic);
        return String.join(" ", parts);
    }
}

class Person {
    private Name name;
    private int height;
    private Person father;

    public Person(Name name, int height) {
        this(name, height, null);
    }

    public Person(Name name, int height, Person father) {
        if (name == null) {
            throw new IllegalArgumentException("Имя человека не должно быть пустым.");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Рост должен быть положительным числом.");
        }
        this.name = name.copy();
        this.height = height;
        this.father = father;
        if (father != null) {
            this.name.setSurnameIfMissing(father.name.getSurname());
            if (this.name.getPatronymic() == null && father.name.getFirstName() != null) {
                this.name.setPatronymicIfMissing(makePatronymic(father.name.getFirstName()));
            }
        }
    }

    public Person(String firstName, int height) {
        this(new Name(firstName), height, null);
    }

    public Person(String firstName, int height, Person father) {
        this(new Name(firstName), height, father);
    }

    private static String makePatronymic(String firstName) {
        if (firstName.endsWith("й") || firstName.endsWith("ь")) {
            return firstName.substring(0, firstName.length() - 1) + "евич";
        }
        if (firstName.endsWith("а") || firstName.endsWith("я")) {
            return firstName.substring(0, firstName.length() - 1) + "ич";
        }
        return firstName + "ович";
    }

    @Override
    public String toString() {
        return name + ", рост: " + height;
    }
}

class Route {
    private City destination;
    private int cost;

    public Route(City destination, int cost) {
        if (destination == null) {
            throw new IllegalArgumentException("Город назначения не задан.");
        }
        if (cost < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной.");
        }
        this.destination = destination;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return destination.getName() + ":" + cost;
    }
}

class City {
    private String name;
    private List<Route> routes;

    public City(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название города не должно быть пустым.");
        }
        this.name = name.trim();
        this.routes = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addRoute(City destination, int cost) {
        routes.add(new Route(destination, cost));
    }

    @Override
    public String toString() {
        String routeList = routes.stream()
                .map(Route::toString)
                .collect(Collectors.joining(", "));
        return name + " -> [" + routeList + "]";
    }
}

class Cat {
    private String name;

    public Cat(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя кота не должно быть пустым.");
        }
        this.name = name.trim();
    }

    public void meow() {
        System.out.println(name + ": мяу!");
    }

    public void meow(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество мяуканий должно быть положительным.");
        }
        System.out.println(name + ": " + String.join("-", Collections.nCopies(count, "мяу")) + "!");
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
