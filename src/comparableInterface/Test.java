package comparableInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        List<People> peopleList= List.of(
                new People(10,"Ana", 30),
                new People(2,"Luis", 25),
                new People(7,"Camila",28)
        );

        //Orden Natural
        List<People> naturalOrder = new ArrayList<>(peopleList);
        Collections.sort(naturalOrder);
        System.out.println(naturalOrder);
    }
}
