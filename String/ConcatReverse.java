class ConcatReverse {
    public String concatReverse(String s1, String s2) {
        // code here
        StringBuilder s = new StringBuilder(s1);
        s.append(s2);
        return s.reverse().toString();
    }
}
