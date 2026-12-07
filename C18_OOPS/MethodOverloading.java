package C18_OOPS;

public class MethodOverloading {
    static void type(){
        System.out.println("noo parameters");
    }
    static void type(int a){
        System.out.println("interger data type");
    }
    public static void main(String[] args) {
        type();
        type(0);
    }
}
