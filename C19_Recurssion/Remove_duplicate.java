package C19_Recurssion;

public class Remove_duplicate {

    static void removeduplicate(String str,int idx,StringBuilder newStr,boolean map[]){
        if (idx==str.length()) {
            System.out.println(newStr);
            return ;
        }

        char ch = str.charAt(idx);
        if (map[ch-'a']) {
            //duplicate
            removeduplicate(str, idx+1, newStr, map);
        }else{
            map[ch-'a']=true;
            newStr.append(ch);
            removeduplicate(str, idx+1, newStr, map);
        }
    }
    public static void main(String[] args) {
        removeduplicate("akiiiiif", 0, new StringBuilder(""), new boolean[26]);
    }    
}
