package BasicProgram;

public class FirstProgram {
    int a;
    int b;
    double c;


    public void addProgram(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println(a+b);
    }

    public void subProgram(int b, double c){
        this.b = b;
        this.c = c;
        System.out.println(b - c);
    }
    public static void main(String[] args) {
        FirstProgram fp = new FirstProgram();
        fp.addProgram(12,20);
        fp.subProgram(100,50);



    }
}
