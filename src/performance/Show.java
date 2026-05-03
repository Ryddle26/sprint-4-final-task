package performance;

import people.Actor;
import people.Director;


import java.util.ArrayList;
import java.util.Objects;

public class Show {
    protected String title;
    protected int duration;
    protected Director director;
    public ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Show show = (Show) o;
        return duration == show.duration && Objects.equals(title, show.title) &&
                Objects.equals(director, show.director) &&
                Objects.equals(listOfActors, show.listOfActors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, duration, director, listOfActors);
    }

    public String getTitle() {
        return title;
    }

    //Печать списка всех актеров
    public void printAllActors(ArrayList<Actor> listOfActors) {
        if (listOfActors.isEmpty()) {
            System.out.println("Список актеров пуст");
        } else {
            for (Actor actor : listOfActors) {
                System.out.println(actor.toString());
            }
        }
    }

    //Добавление нового актера в список
    public void addNewActor(Actor actor) {
        if (!listOfActors.contains(actor)) {
            listOfActors.add(actor);
        } else {
            System.out.println("Попытались добавить " + actor + " в постановку " + this.title +
                    ", но данный актер уже есть в списках.");
        }
    }

    public void changeActors(Actor actorToAdd, String surnameToRemove, String nameToRemove) {
        boolean actorFound = false;
        if(!listOfActors.isEmpty()) {
            for (int i = 0; i < listOfActors.size(); i++) {
                Actor currentActor = listOfActors.get(i);
                if (currentActor.getSurname().equals(surnameToRemove) &&
                        currentActor.getName().equals(nameToRemove)) {
                    listOfActors.remove(i);
                    listOfActors.add(actorToAdd);
                    actorFound = true;
                    break;
                }
            }
            if (!actorFound) {
            System.out.println("Такой актер не найден");
            }
        } else {
            System.out.println("Список пуст");
        }
    }
}
