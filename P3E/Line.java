package P3E;

public class Line
{
    private int a;
    private int b;
    private int c;
    private int x;
    private int y;
    
    public Line(){
        a = 0;
        b = 0;
        c = 0;
        x = 0;
        y = 0;
    }
    
    public Line(int initA, int initB, int initC, int initX, int initY){
        int a = initA;
        int b = initB;
        int c = initC;
        int x = initX;
        int y = initY;
    }
    
    public boolean solution(){
        double answer = (a * x) + (b * y) + c;
        
        if (answer == 0) {
            return true;
        }else{
            return false;
        }
    }

    public double getSlope(){
        double slope = -a / b;
        return slope;
    
    }
    
    public String toString(){
        if (solution() == true){
            return "The slope is " + getSlope() + ". It is on the line because " + a + "(" + x + ")" + " + " + b + "(" + y + ")" + " + " + c + "b = 0.";
        }else{
            return "The slope is " + getSlope() + ". It is not ib the line because " + a + "(" + x + ")" + " + " + b + "(" + y + ")" + " + " + c + "does not equal to 0.";
        } 
    }

}


