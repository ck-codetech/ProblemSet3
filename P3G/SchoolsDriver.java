package P3G;

import java.util.*;

public class SchoolsDriver{
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<String>();
        System.out.println("NEW RUN".substring(0,3));
        names.add("UCLA");
        names.add("UC Berkeley");
        names.add("USC");
        names.add("UCSD");
        names.add("UCI");
        names.add("UCR");
        names.remove(1);
        names.add(1, "Cal State");
        int total = 0;
        for(int i = 0; i < names.size(); i++){
            if(names.get(i).equals(null)){
                System.out.println("Error! It is not in the system.");
            }else{
                total += names.get(i).length();
                System.out.println(names.get(i) + " subtotal: " + total);
            }
        } 
        System.out.println("total1: " + total);
        int total1 = 0;
        for (String name:names){
            total1 += name.length();
            System.out.println("name2." + name + " total = " + total1);
        }
    }          
}




