package C18_OOPS;

public class MethodOverriding extends A{
    public static void main(String[] args) {
        MethodOverriding m1 = new MethodOverriding(10,20);
        m1.disp();
        A a1 = m1;
        a1.disp();

    }
    int y=10;
    /**
     * @param x
     * @param y
     */
    MethodOverriding(int x,int y){
        super(x);
        this.y = y;
    }
    @Override 
    void disp(){
        System.out.println("hello"+x+y);
    }
}
abstract class A{
    int x=10;
    A(int x){
        this.x=x;
    }
    void disp(){
        System.out.println("hiiiii");
    }
}
