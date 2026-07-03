import java.util.*;
public class hashmap {
    public static void main(String[] args){
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 200);
        hm.put("China", 30);
        hm.put("US", 892);
        System.out.println(hm);

        int population = hm.get("India");
        System.out.println(population);

        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Indonesia"));

        System.out.println(hm.remove("China"));
        System.out.println(hm);

        System.out.println(hm.size());

        hm.clear();
        System.out.println(hm.isEmpty());
    }
}
