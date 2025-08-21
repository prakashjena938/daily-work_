public class hide {
    public static void main(String[] args) {

A A= new A();
        System.out.println(A.get());

    }
}

class A {
    private int a = 5;

    public void set(int a) {
        a = this.a;
        
    }



    public int get() {
        return a;
    }
}
