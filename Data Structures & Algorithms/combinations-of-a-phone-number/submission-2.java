class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits.isEmpty()) return res;
        String[] digitToChar = {" ", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        res.add("");
        for(char digit : digits.toCharArray()){
            List<String> tmp = new ArrayList<>();
            for(String curStr : res){
                for(char c: digitToChar[digit - '0'].toCharArray()){
                    tmp.add(curStr + c);
                }
            }
            res = tmp;
        }
        return res;
    }
}
