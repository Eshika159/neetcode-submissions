class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        for(int i = 0; i< s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        //freq,char
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for(int i =0; i<26; i++){
            if(freq[i] > 0){
                maxHeap.offer(new int[]{freq[i], i});
            }
        }
        int[] prev = null;
        StringBuilder res = new StringBuilder();
        while(!maxHeap.isEmpty() || prev!= null) {
            if(prev!=null && maxHeap.isEmpty())
            return "";
            //we only keep ele in prev that still has count to process
            int[] curr = maxHeap.poll();
            res.append((char)(curr[1]+'a'));
            curr[0]--;

            if(prev!=null){
                maxHeap.offer(prev);
                prev = null;
            }
            if(curr[0] > 0){
                prev = curr;
            }

        }
        return res.toString();
    }
}