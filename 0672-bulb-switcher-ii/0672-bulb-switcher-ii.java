class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set = new HashSet<>();

        int limit = Math.min(n, 6);

        for (int i = 0; i < 16; i++) {
            int count = Integer.bitCount(i);

            if (count % 2 == presses % 2 && count <= presses) {
                int state = 0;

                for (int j = 0; j < limit; j++) {
                    int bit = 1;

                    if ((i & 1) != 0) bit ^= 1;
                    if ((i & 2) != 0 && j % 2 == 1) bit ^= 1;
                    if ((i & 4) != 0 && j % 2 == 0) bit ^= 1;
                    if ((i & 8) != 0 && j % 3 == 0) bit ^= 1;

                    state = (state << 1) | bit;
                }

                set.add(state);
            }
        }

        return set.size();
        
    }
}