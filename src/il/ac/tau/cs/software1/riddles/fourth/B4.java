package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String>{
    private int i = 0;
    private int k;
    private String[] strings;
    public B4(String[] strings,int k){
        this.strings = strings;
        this.k = k;

    }
    public boolean hasNext(){
        if(i <= k * strings.length -1){
            return true;
        }
        return false;
    }
    public String next(){
        String res = strings[i % strings.length];
        i++;
        return res;
    }
	
}
