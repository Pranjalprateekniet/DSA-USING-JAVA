class Solution {
    public String resultingString(String s) {
        StringBuilder st=new StringBuilder();
        for(char ch :  s.toCharArray()){
            if(st.length()>0){
                char t=st.charAt(st.length()-1);
                int d=Math.abs(t-ch);
                if(d==1 || d==25){
                    st.deleteCharAt(st.length()-1);
                    continue;
                }
            }
            st.append(ch);
        }
        return  st.toString();
    }
}