package Practice;
import java.util.*;
public class CharacterFrequency {
    public static void main(String[] args) {
        HashMap<Character, Integer> map = new HashMap<>();
        String s = "banana";

        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Character frequency : ");
        System.out.println(map);
    }
}
