import Persons.Actor;
import Persons.Director;
import java.util.HashMap;
import java.util.ArrayList;

public class Show {
    private String title;
    private double duration;
    private Director director;
    private ArrayList<Actor>listOfActors;
    private static HashMap<String, ArrayList<Actor>> mapOfShowActor = new HashMap<>();

    public Show(String title, double duration,Director director, ArrayList<Actor>listOfActors) {
        this.director = director;
        this.duration = duration;
        this.listOfActors = listOfActors;
        this.title = title;

        mapOfShowActor.put(title, listOfActors);
    }

    public void printDirector(){
        System.out.println(director.toString());
    }

    public void addActor(Actor actor){
        listOfActors.add(actor);
    }

    public void printActor(){
        ArrayList actors = mapOfShowActor.get(this.getTitle());
        if(actors != null) {
            System.out.println(actors.toString());
        }else{
            System.out.println("Список пуст!");
        }
    }


    public String getTitle() {
        return title;
    }


//    public HashMap<String, ArrayList<Actor>> getListOfActors(HashMap<String, ArrayList<Actor>>listHashMap) {
//        return listOfActors;
  //  }
    public static void setActorInShow(String showName, Actor actor){
       if((showName != null) && actor != null){
           if(mapOfShowActor.containsKey(showName)) {
               ArrayList<Actor> listOfActors = mapOfShowActor.get(showName);
               if(listOfActors.contains(actor)) {
                   System.out.println("В этой постановке уже есть этот актёр!");
               }else {
                   System.out.println("Актёр " + actor.getFullName() + " добавлен в постановку " + showName);
                   listOfActors.add(actor);
               }
           }else{
               ArrayList <Actor> listOfActors = new ArrayList<>();
               mapOfShowActor.put(showName, listOfActors);
           listOfActors.add(actor);
           }
       }else {
           System.out.println("Невозможно добавить пустое значение.");
       }
    }

    public void refactorListOfActor(String replaseSecondName, String newSecondName) {

        ArrayList<Actor> listShow = mapOfShowActor.get(this.title);
        if(listShow != null) {
            int index = -1;
            Actor newActor = null;
            ArrayList<Actor> allActor = Actor.getAllActors();
            if (replaseSecondName != null && newSecondName != null) {
                for (int i = 0; i < listShow.size(); i++) {
                    Actor actor = listShow.get(i);
                    if (actor.getSecondName().equals(replaseSecondName)) {
                        index = i;
                        break;
                    }else {
                        System.out.println("Не найден актёр с такой фамилией!");
                    }
                }
                for (Actor actor : allActor) {
                    if (actor.getSecondName().equals(newSecondName)) {
                        newActor = actor;
                        break;
                    }else {
                        System.out.println("Нет таких актёров в общем списке театра!");
                    }
                }
                listShow.set(index, newActor);
                System.out.println("Мы заменили " + replaseSecondName + " на " + newSecondName +
                        "в постановке " + getTitle());
            } else {
                System.out.println("Не найден заменяемый актёр в этой постановке!");
            }
        }
    }
//            int hashReplase = actor.hashCode();
//            int indexActor = listShow.indexOf(replaseSecondName);
//            int hashActor;
//            if(allActor.contains(newSecondName)){
//                for (Actor actor : allActor){
//                    if(actor.getSecondName().equals(newSecondName)){
//                        hashActor = actor.hashCode();
//                    }
//                }
//            }
}

    /*public void printActor(ArrayList<Actor>actors){
        for (Actor actor : actors){
            System.out.println(actor);
            }
        }*/



