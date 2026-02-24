package snippet;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class StreamTest {

    @Test
    public void countNamesStartingWithA() {

        ArrayList<String> name = new ArrayList<>();

        name.add("Advika");
        name.add("Anu");
        name.add("Priyanka");
        name.add("Array");
        name.add("sagar");

        long c = name.stream()
                     .filter(s -> s.startsWith("A"))
                     .count();

        System.out.println("Count = " + c);
    }
}



