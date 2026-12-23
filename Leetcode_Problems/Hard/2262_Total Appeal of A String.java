class Solution {
    public long appealSum(String s)
    {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        long totalAppeal = 0;
        int n = s.length();

        for (int i = 0; i < n; i++)
        {
            int c = s.charAt(i) - 'a';
            long leftChoices = i - lastSeen[c];
            long rightChoices = n - i;

            totalAppeal += leftChoices * rightChoices;
            lastSeen[c] = i;
        }
        return totalAppeal;
    }
}