class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap <String,Integer> mp = new LinkedHashMap <>();
        int cnt=0;
        for(int i=0;i<arr.length;i++) {
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        for(String key:mp.keySet()) {
            if(mp.get(key)==1) {
                cnt++;
                if(cnt==k) {
                    return key;
                }
            } 
        }
        return "";
    }
}