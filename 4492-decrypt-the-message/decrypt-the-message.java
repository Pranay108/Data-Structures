class Solution {
    public String decryptMessage(String s) {
        String[] arr = s.split(" ");
        StringBuilder result = new StringBuilder();

   for (String x : arr) {

    String[] temp = x.split("#");

    String word = temp[0];
    int num = Integer.parseInt(temp[1]);

    StringBuilder ans = new StringBuilder();
    for (int i = 0; i < word.length(); i++) {
       char ch = word.charAt(i);
       int ns = num % 26;
       char shifted = (char) ('a'+(ch-'a'+26-ns)%26);
       ans.append(shifted);
    }
     result.append(ans).append(" ");
    
}
return result.toString().trim();
    }
}