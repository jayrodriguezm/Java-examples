package example11;

import org.apache.commons.lang3.StringUtils;

public class ApacheCommonsExample {
    public static void main(String[] args) {
        String str = "Hello world";

        // Check if the string is empty
        boolean isEmpty = StringUtils.isEmpty(str);
        System.out.println("Is the string empty? " + isEmpty);

        String reversed = StringUtils.reverse(str);
        System.out.println("Reversed string: " + reversed);
    }
}
