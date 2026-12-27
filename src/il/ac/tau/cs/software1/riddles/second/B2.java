package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private static int t = 0;

    public A2 getA(int num){
        t = num;
        return (new B2());

    }
    @Override
    public String foo(String str){
        return str.substring(0,str.length()/(t+1));
    }
	
}
