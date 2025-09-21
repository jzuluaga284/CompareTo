package comparatorInterface;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class People  {

    private String name;
    private int age;

    public People(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "People{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static void main(String[] args) {

        List<People> peopleList = Arrays.asList(
                new People("Ana", 30),
                new People("Luis", 25),
                new People("Maria", 28),
                new People("Ana", 22)
        );

        // Order by name
        peopleList.sort(Comparator.comparing(People::getName));
        System.out.println(peopleList);

        // Order by age
        peopleList.sort(Comparator.comparing(People::getAge));
        System.out.println(peopleList);

        //Order by name, and if there is draw, used by age
        peopleList.sort(
                Comparator.comparing(People::getName)
                        .thenComparingInt(People::getAge)
        );
        System.out.println(peopleList);
    }
}
