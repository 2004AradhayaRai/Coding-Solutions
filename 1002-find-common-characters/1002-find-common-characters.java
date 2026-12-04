class Solution {
    public List<String> commonChars(String[] words) {
        HashMap <Character,Integer> mp1 = new HashMap <>();

        for(int i=0;i<words[0].length();i++) {
            char ch = words[0].charAt(i);
            mp1.put(ch,mp1.getOrDefault(ch,0)+1);
        }
        for(int i=1;i<words.length;i++) {
            HashMap <Character,Integer> mp2 = new HashMap <>();

            for(int j=0;j<words[i].length();j++) {
                char ch = words[i].charAt(j);
                mp2.put(ch,mp2.getOrDefault(ch,0)+1);
            }

            for (char ch : mp1.keySet()) {
                mp1.put(ch,Math.min(mp1.get(ch),mp2.getOrDefault(ch,0)));
            }
        }
        List <String> list = new ArrayList <>();
        for(char ch : mp1.keySet()) {
            for(int i=0;i<mp1.get(ch);i++) {
                list.add(String.valueOf(ch));
            }
        }
        return list;
    }
}