// Java Inner and outer Classes

package inner_or_outer;

 class outer {
    int y=70;
    class inner{
        int x=10;

    }
}
public class in_out_access {
        public static void main(String[] args) {
        outer out = new outer();
        outer.inner in =  out.new inner();
        System.out.println(in.x);
        System.out.println(out.y);
        System.out.println();
    }
}
