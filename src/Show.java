import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.util.ArrayList;
import java.util.Objects;

public class Show {
    private String title;
    private int duration;
    private Director director;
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
        }
    }

    public void changeActors(Actor actorToAdd, String surnameToRemove) {
        boolean actorFound = false;
        if(!listOfActors.isEmpty()) {
            for (int i = 0; i < listOfActors.size(); i++) {
                if (listOfActors.get(i).getSurname().equals(surnameToRemove)) {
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
