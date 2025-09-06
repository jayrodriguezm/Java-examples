package example11;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;

import java.util.List;

public class GoogleGuavaExample {
    public static void main(String[] args) {
        // Join strings with a separator
        String result = Joiner.on(", ").join("apple", "banana", "cherry");
        System.out.println("Joined string: " + result);

        // Create a list using Guava
        List<String> fruits = Lists.newArrayList("apple", "banana", "cherry");
        System.out.println("Fruit list: " + fruits);
    }
}
