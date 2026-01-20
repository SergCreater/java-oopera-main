package Persons;

import java.util.ArrayList;
import java.util.Objects;

public class Actor extends Person {
   double height;
   private static ArrayList<Actor> allActors = new ArrayList<>();

    public Actor(String firstName, String secondName, Gender gender, double height) {
        super(firstName, secondName, gender);
        this.height = height;

        allActors.add(this);
    }

    @Override
    public String toString(){
        return super.toString() + "(" + height + ") см рост.";
    }

    public String getFullName(){
        return getFirstName() + getSecondName();
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){return  true;}
        if(obj == null || obj.getClass() != this.getClass()){return false;}
        boolean result = Objects.equals(this.getFirstName(),((Actor) obj).getFirstName()) &&
                Objects.equals(this.getSecondName(), ((Actor) obj).getSecondName())&&
                Objects.equals(this.getGender(),((Actor) obj).getGender());
                return result;
    }

    @Override
    public int hashCode(){
         int hash = Objects.hash(getFirstName());
         hash = hash * 17;
         hash = hash + (Objects.hash(getSecondName()) * 31);
         hash = hash + (Objects.hash(getGender()));
         return hash;
    }
    public static ArrayList getAllActors(){
        return allActors;
    }
}
