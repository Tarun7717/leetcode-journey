class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String str ="";
        for(int i=0;i<words.length;i++){

            
            str+=words[i];

            if(str.length()>=s.length()){
                break;
            }

            if(str.equals(s.substring(0,str.length()))){
                continue;
            }else{
                return false;
            }
                           
        }

        if(s.equals(str)){
            return true;
        }
        return false;
    }
}