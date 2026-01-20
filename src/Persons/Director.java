package Persons;

public class Director extends Person {
    int numberOfShows;

    public int getNumberOfShows() {
        return numberOfShows;
    }

    public void setNumberOfShows(int numberOfShows) {
        this.numberOfShows = numberOfShows;
    }

    public Director(String firstName, String secondName, Gender gender, int numberOfShows) {
        super(firstName, secondName, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString(){
        return super.toString() + " Постановок на счету: " + numberOfShows;
    }
}
