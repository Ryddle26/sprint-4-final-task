package people;

public class Director extends Person {
    protected int numberOfShows;

    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return super.toString() +
                "numberOfShows=" + numberOfShows +
                '}';
    }


    //Печать информации о режиссере
    public void printDirector() {
        System.out.println(getName());
        System.out.println(getSurname());
    }
}
