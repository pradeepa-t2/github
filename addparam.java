public class addparam {
    void sum(int a,int b){
        System.out.println(a+b);
    }
    void sub(int a,int b){
        System.out.println(a-b);
    }
    void mul(int a,int b){
        System.out.println(a*b);
    }
    void div(int a,int b){
        System.out.println(a/b);
    }
        public static void main(String[] args) {
        addparam ap=new addparam();
        ap.sum(10,20);
        ap.sub(50,30);
        ap.mul(12,5);
        ap.div(30,5);
    }
}
