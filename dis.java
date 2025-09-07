public class dis {
    void sum(int a,int b){
        System.out.println(a+b);;
    }
    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }
    public static void main(String[] args) {
        dis ob=new dis();
        ob.sum(10,12);
        ob.sum(5,8,13);
    }
}
