package C18_OOPS;
class Encapsulation{
    private String name;
    public void setName(String name) {
        this.name = name;
    }

}
class Inheritance{
    int c;
    Inheritance(){
        System.out.println("hii there i am construtor");
    }
    Inheritance(int c){
        this.c=c;
        this();
    }
}
class a extends Inheritance{
    a(int c){
        super(c);
    }
}
interface Abstraction{
    //hiding the complexity of the program and exposing the 
    //required functionalities to the end users

}
class Polymorphism{

}
public class principles {
    public static void main(String[] args) {
        a a1 =new a(0);
    }
}
