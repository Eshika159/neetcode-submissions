class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i =0; i <strs.length; i++) {
            char[] st = strs[i].toCharArray();
            Arrays.sort(st);
            String s = new String(st);
            if(map.containsKey(s)) {
                map.get(s).add(strs[i]);
            } else {
                map.put(s, new ArrayList<>());
                map.get(s).add(strs[i]);
            }
        }
        map.forEach((key, value) -> {
            res.add(value);
        });
        return res;
    }
}
