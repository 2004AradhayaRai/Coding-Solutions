class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean []state = new boolean [101];
        for(int bulb:bulbs) {
            state[bulb] = !state[bulb];
        }
        List <Integer> list = new ArrayList<>();
        for(int i=0;i<state.length;i++) {
            if(state[i]) {
                list.add(i);
            }
        }
        return list;
    }
}