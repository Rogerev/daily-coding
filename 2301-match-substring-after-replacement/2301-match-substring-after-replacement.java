class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        String[] allowed = new String[128];  // allowed[c]: what c may be replaced with
        Arrays.fill(allowed, "");
        for (char[] m : mappings)
            allowed[m[0]] += m[1];
        StringBuilder pattern = new StringBuilder();
        for (char c : sub.toCharArray())
            pattern.append('[').append(c).append(allowed[c]).append(']');
        return java.util.regex.Pattern.compile(pattern.toString()).matcher(s).find();
    }
}