package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3{
    private static String m;
    public B3(String s){
        super(s);
        m = s;

    }
    public String getMessage(){
        return m;
    }
    @Override
    public void foo(String s) throws B3{
        B3 b = new B3(s);
        throw b;

    }
	
}