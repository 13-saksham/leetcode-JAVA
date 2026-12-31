class Solution {
    public String largestGoodInteger(String num) {

        String ans = "";

        for(int i = 0; i < num.length()-2; i++){

            char ch = num.charAt(i);

            if(ch == num.charAt(i+1) &&
               ch == num.charAt(i+2)){

                if(ans.isEmpty() || ch > ans.charAt(0)){

                    ans = num.substring(i, i+3);
                }
            }
        }

        return ans;
    }
}