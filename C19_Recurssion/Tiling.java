package C19_Recurssion;

public class Tiling {
    //tiling problem
    // given a 2*n board and tiles of size 2*1, count the number of ways to tile th egiven board using the 2*1.


    // base case  ==0 

    //if there is noo tiles still that is also a way

    //n!/(n-r)! r! 
    

    //for each level we have a choice to select either we have to place a tile in horzontal or vertical
    //for if i am plaing vertical then we have to call v+f(n-1)
    //for if i am plaing horizontal then we have to call h+f(n-2)

    //total palce is f(n-1)+f(n-2)
    static int place(int n){
        if (n==0 || n==1) {
            return 1;
        }
        return place(n-1) + place(n-2);
    }
    public static void main(String[] args) {
        System.out.println(place(4));
    }
}
