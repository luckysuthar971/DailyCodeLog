class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < ransomNote.length(); i++) {
            char ch = ransomNote.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        int counter = 0;
        for (int i = 0; i < ransomNote.length(); i++) {
            char ch = ransomNote.charAt(i);
            if (map2.getOrDefault(ch, 0) >= map.get(ch)) {
                counter++;
            }
        }
        if (counter == ransomNote.length()) {
            return true;
        } else {
            return false;
        }
    }
}