class Solution {
    public int findCenter(int[][] matrix) {
        int rows = matrix.length;
        Map<Integer, Integer> count = new HashMap<>();

        for (int r = 0; r < rows; r++) {
            Set<Integer> seenInRow = new HashSet<>();
            for (int c = 0; c < matrix[r].length; c++) {
                int val = matrix[r][c];
                if (!seenInRow.contains(val)) {
                    seenInRow.add(val);
                    int nextCount = count.getOrDefault(val, 0) + 1;
                    count.put(val, nextCount);
                    if (nextCount == rows) {
                        return val;
                    }
                }
            }
        }
        return -1;
        
    }
}