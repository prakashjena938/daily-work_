
// Static Inner Class
package inner_or_outer;

class outer{
    int y=20;
   static class inner{
int x=70;
    }
}


public class Static_inner {
    public static void main(String[] args) {
        outer out = new outer();

        // An inner class can also be static, which means that you can access it without creating an object of the outer class:
        outer.inner in = new outer.inner();

        System.out.println(out.y);
        System.out.println(in.x);
        
    }
    
}
