package C18_OOPS;

//access specifier class classname{}

class Pen{
    private String color;
    private int tip;
    void changeColor(String color){
        this.color=color;
    }
    public int getTip() {
        return tip;
    }
    
    void setTip(int x){
        this.tip=x;
    }
    String getColor(){
        return this.color;
    }
    Pen(){
        color="blue";
        tip =5;
    }
}
public class ClassAndObjects {
    public static void main(String[] args) {
        Pen pen1 = new Pen();
        pen1.changeColor("black");
        System.out.println(pen1.getColor());
    }    
}
