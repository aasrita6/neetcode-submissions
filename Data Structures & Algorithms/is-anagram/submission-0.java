class Solution {
    public boolean isAnagram(String s, String t) {
        char a1[]=s.toCharArray();
        char a2[]=t.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        boolean f=false;
        if(Arrays.equals(a1,a2)){
            f=true;
        }
        return f;
    }
}
