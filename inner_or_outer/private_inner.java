
// Private Inner Class
package inner_or_outer;

class outer{
    int y=50;

   private class inner{
                   int x = 31;
        void show() {
            System.out.println("Inner x = " + x);
        }
           
    }
}

// Unlike a "regular" class, an inner class can be private or protected. If you don't want outside objects to access the inner class, declare the class as private:
public class private_inner {
    public static void main(String[] args) {
        outer out  =new outer();
        // outer.inner in =out.new inner();  

        System.out.println(out.y);

    }

    
}