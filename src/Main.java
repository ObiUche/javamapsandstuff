import java.util.*;

public class Main {
    public static void main(String[] args) {
        Hashtable<String, Integer> table = new Hashtable<String, Integer>();

        table.put("number 1", 1);
        table.put("number 2,", 2);
        table.put("number 3", 3);

        System.out.println(table);


        HashMap<String, String> phoneBook = new HashMap<>();

        phoneBook.put("Obinna" , "07770675516");
        phoneBook.put("James" , "07770234216");
        phoneBook.put("Henrietta" , "07553792325");

        System.out.println(phoneBook);


        // puts if the key specified is abesent
        phoneBook.putIfAbsent("Jeremy", "2223345322");
        // doesnt put the second one because jemery isnt absent

        phoneBook.putIfAbsent("Jeremy", "22233345322");
        phoneBook.putIfAbsent("Heather", "07757382993");


        // puts the
        System.out.println("Get or default and this returns Heather value " + phoneBook.getOrDefault("Heather","4334345363"));
        System.out.println(phoneBook);


        // Map is immutable hasmap treemap and linkedlistmap arent

        Map<String , String> House = Map.of(
                "Hello", "World",
                "Dave", "Agartha"
        );

        System.out.println(House);

        //  Thread safe map
        Map<String, String> threadSafe = Collections.synchronizedMap(House);

    }
}
