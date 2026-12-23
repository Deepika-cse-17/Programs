import java.util.Scanner;
class firstDigit {
    public static int firsDigit(int n) {
        // code here
        while(n >= 10){
            n /= 10;
        }
        return n;
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    System.out.println(firsDigit(n));
    sc.close();
  }
}
