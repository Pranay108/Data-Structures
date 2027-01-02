class Solution {
    public int secondHighest(String s) {
        int maxi = -1;
        int smaxi = -1;
        Set<Integer> set = new HashSet<>();
                for(int i = 0; i < s.length(); i++) {
                  char ch = s.charAt(i);
                if(Character.isDigit(ch)){
                    int num = ch-'0';
                    if(num>maxi){
                        smaxi =maxi;
                        maxi = num;
                    }
                    else if(num>smaxi && num != maxi){
                        smaxi = num;
                    }
                    
          }
                }
          return smaxi;
    }
}