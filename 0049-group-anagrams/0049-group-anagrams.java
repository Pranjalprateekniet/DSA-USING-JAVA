class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>map=new HashMap<>();
        for(String word : strs){
            char[] ch=word.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            List<String>group=map.getOrDefault(key,new ArrayList<>());
            group.add(word);
            map.put(key,group);
        }
        return new ArrayList<>(map.values());
    }
}