package Practice;
import java.util.*;
public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        HashMap<Character, Integer> map = new HashMap<>();
        String s = "swiss";

        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char res = ' ';
        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            if(map.get(ch) == 1){
                res = ch;
                break;
            }
        }
        
        System.out.println("First Non-Repeating char : " + res);
    
    }
}
