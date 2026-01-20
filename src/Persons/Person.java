package Persons;

import java.util.Objects;

public class Person {
    private String firstName;
    private String secondName;
    Gender gender;

    public Person(String firstName, String secondName, Gender gender){
    this.firstName = firstName;
    this.secondName = secondName;
    this.gender = gender;
}

@Override
public boolean equals(Object obj){
        if(this == obj){return true;}
        if(obj == null || obj.getClass() != this.getClass()){return false;}
        return Objects.equals(this.getFirstName(), ((Person) obj).getFirstName()) &&
                Objects.equals(this.getSecondName(), ((Person) obj).getSecondName()) &&
                Objects.equals(this.getGender(), ((Person)obj).getGender());
}

@Override
public int hashCode(){
    int hash = getFirstName().hashCode() * 17;
    hash = hash + (getSecondName().hashCode() * 31);
    hash = hash + (getGender().hashCode() * 13);
    return  hash;
}

    public String getFirstName(){
        return this.firstName;
    }

    public String getSecondName(){
        return secondName;
    }

    @Override
    public String toString(){
        return firstName + secondName + "(" + gender + ")";
    }

    public Gender getGender() {
        return gender;
    }
}
