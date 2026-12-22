package P3H;

import java.util.*;

public class SchoolsDriver{
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<String>();
        
        names.add("Arellano");
        names.add("Murphy");
        names.add("Park");
        names.add("Lee");
        names.add("Gayl");
        for(int i = 0; i < names.size(); i++){
            System.out.println(names.get(i));
        }
    }
}


