package OOP;

 class Lockerapp {
     private int m = 50000;
     public void dpst(int amt){
         if(amt>0){
             m=m+amt;
         }
     }
     public void wd(int amt){
         if(amt>0&&amt<=m){
             m=m-amt;
         }
         else{
             System.out.println(("invalid widthdrawal"));
         }
     }
     public int Cb(){
         return m;
     }


     }

     public class Locker {
         public static void main(String[] args) {
             Lockerapp l = new Lockerapp();
             System.out.println(("balance before deposit "+l.Cb()));
           l.dpst(5000);
             System.out.println(("balance After deposit "+l.Cb()));
           l.wd(500);
           System.out.println(("Final balance "+l.Cb()));
         }

     }