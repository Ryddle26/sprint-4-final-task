import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {

        System.out.println("Поехали!");

        Actor actor1 = new Actor("Чел", "Крутой", Gender.MALE, 175);
        Actor actor2 = new Actor("Чувиха", "Бомбезная", Gender.FEMALE, 160);
        Actor actor3 = new Actor("Столб", "Фонарный", Gender.MALE, 190);

        Director director1 = new Director("Володя", "Просто", Gender.MALE, 2);
        Director director2 = new Director("Екатерина", "Непростая", Gender.FEMALE, 1);

        Person musicAuthor = new Person("Миранда", "Лин-Мануэль", Gender.MALE);
        Person choreographer = new Person("Саша", "Иванова", Gender.FEMALE);

        Show regularShow = new Show("Обычное шоу", 90, director1);
        Ballet swanLake = new Ballet("Лебединое озеро", 120, director2,
                musicAuthor, "Классный балет, всем смотреть", choreographer);
        Opera otello = new Opera("Отелло", 160, director1,
                musicAuthor, "Хорошая опера для настоящих ценителей", 5);

        regularShow.addNewActor(actor1);
        regularShow.addNewActor(actor2);

        swanLake.addNewActor(actor2);
        swanLake.addNewActor(actor3);

        otello.addNewActor(actor1);
        otello.addNewActor(actor3);

        System.out.println("Список актеров на " + regularShow.getTitle() );
        regularShow.printAllActors(regularShow.listOfActors);
        System.out.println("Список актеров на " + swanLake.getTitle() );
        swanLake.printAllActors(swanLake.listOfActors);
        System.out.println("Список актеров на " + otello.getTitle() );
        otello.printAllActors(otello.listOfActors);

        System.out.println("Произошла замена актеров");
        swanLake.changeActors(actor1, "Бомбезная");
        System.out.println("Список актеров на " + swanLake.getTitle() );
        swanLake.printAllActors(swanLake.listOfActors);

        System.out.println("Пытаемся заменить несуществующего актера");
        swanLake.changeActors(actor3, "Лучший");

        System.out.println("Либретто к балету:");
        swanLake.printLibretto();

        System.out.println("Либретто к опере:");
        otello.printLibretto();
    }
}
