import Persons.Actor;
import Persons.Director;
import Persons.Gender;
import Persons.Person;

import java.util.*;

public class Theatre {

    public static void main(String[] args) {
        HashMap<String, ArrayList<Actor>> mapOfActor = new HashMap<>();

        Actor actor1 = new Actor("Василий", "Иванов", Gender.MALE,185);
        Actor actor2 = new Actor("Аркадий", "Наумов", Gender.MALE,173);
        Actor actor3 = new Actor("Надежда", "Соколова", Gender.MALE,165);

        Director director1 = new Director("Евгений","Прохоров",Gender.MALE,15);
        Director director2 = new Director("Василий","Хохлов",Gender.MALE,35);

        Person musicAuthor = new Person("Егнат","Копейкин", Gender.MALE);
        Person choreographer = new Person("Тамара", "Волочкова", Gender.FEMALE);

        ArrayList<Actor>shelkunchicActorList = new ArrayList<>();

        Show show = new Show("Щелкунчик", 25.15, director1, shelkunchicActorList);
        show.setActorInShow(show.getTitle(), actor1);
        show.setActorInShow(show.getTitle(), actor3);
        show.setActorInShow(show.getTitle(), actor2);
        System.out.println("Актёры играющие в постановке " + show.getTitle());
        show.printActor();
        //добавляю в мап список первого спектакля
        mapOfActor.put(show.getTitle(), shelkunchicActorList);

        ArrayList<Actor> gamletActorList = new ArrayList<>();

        Opera opera = new Opera("Гамлет", 15.5, director2, gamletActorList,
                musicAuthor, "Какой-то текст, наверное лучше была бы ссылка"
                , 73);

        opera.setActorInShow(opera.getTitle(), actor1);
        opera.setActorInShow(opera.getTitle(), actor2);
//        opera.setActorInShow(opera.getTitle(), actor3);
        System.out.println("Актёры играющие в постановке " + opera.getTitle());
        opera.printActor();
        //добавляю в мап список первого спектакля
        mapOfActor.put(opera.getTitle(), gamletActorList);

        ArrayList<Actor>gusLake = new ArrayList<>();

        Ballet ballet = new Ballet("Лебединое Озеро", 23.17, director1, gusLake,
                musicAuthor, "Тут могла бы быть ваша реклама", choreographer);
        ballet.setActorInShow(ballet.getTitle(), actor1);
        ballet.setActorInShow(ballet.getTitle(), actor2);
        ballet.setActorInShow(ballet.getTitle(), actor3);
        System.out.println("Актёры играющие в постановке " + ballet.getTitle());
        ballet.printActor();
        //добавляю в мап список первого спектакля
        mapOfActor.put(ballet.getTitle(), gusLake);

        opera.refactorListOfActor("Иванов","Соколова");
        opera.printActor();
        // Тут надо сделать 5 и 6 пункты




        //Текст либретто для оперы и баллета
        System.out.println(opera.getLibrettoText());
        System.out.println(ballet.getLibrettoText());


    }
}
