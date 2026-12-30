package C19_Recurssion;

public class BinaryString {
    //print all binay string"01010011" with out consecutive
    //010010100101001
    static void bs(String str, int last_place, int n){
        // int n = str.length();
        //base case
        if (n==0) {
            // return "";
            System.out.println(str);
            return ;
        }else if (n==1) {
            // return str;
        }
        //
        // if (last_place==0) {
        //     // str+="0";
        //     //sit 0 on chair 1
        //     bs(str+"0", 0, n-1);
        //     //sit 1
        //     bs(str+"1", 1, n-1);
        // } else{
        //     bs(str+"0", 0, n-1);
        // }

        bs(str+"0", 0, n-1);
        if (last_place==0) {
            bs(str+"1", 1, n-1);
        }

         

    }
    public static void main(String[] args) {
        bs("", 0, 3);
    }
    
}
