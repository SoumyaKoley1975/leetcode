// leetcode solution 1323 in java 

class Solution {
    public int maximum69Number (int num) {
        char[] digits = String.valueOf(num).toCharArray();
        for(int i =0; i<digits.length; i++){
            if(digits[i] == '6'){
                digits[i] = '9';
                break;
            }
        }
        int result = Integer.parseInt(new String(digits));
        return result;
        
    }
}

// soumya
