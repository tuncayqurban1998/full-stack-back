

//public class Main {
//    public static void main(String[] args) {
//
//        int age = 14;
//        if (age > 18){
//            System.out.println("Kece bilersiz");
//        }else{
//            System.out.println("Giris qadagandir");
//        }
// }
//}
//


//  public class Main{
//      public static void main(String[] args) {
//          String a = "Tuncay";
//
//
//          System.out.println("Salam " + a + " "  + " necesen");
//      }
//  }


//
//public class Main {
//    public static void main(String[] args) {
//        int hour = 23;
//        int minute = 30;
//        System.out.print("Her vaxdiniz xeyir olsun ");
//        System.out.print("saat ");
//        System.out.print(hour);
//        System.out.print(":");
//        System.out.print(minute);
//        System.out.println(" dur");
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//        int a = 12;
//        int b = 3;
//        System.out.println(a / b);
//
//    }
//}


//
//public class Main {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 5; i++) {
//            if (i == 3) {
//                continue;
//
//            }
//            System.out.println(i);
//        }
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//     int[] numbers;
//     numbers = new int[10];
//        System.out.println(numbers.length);
//
//    }
//}


//public class Main {
//    public static int sum(int a, int b, int c) {
//        return a + b + c;
//    }
//
//    public static void main(String[] args) {
//        int netice = sum(3,6,5);
//        System.out.println(netice);
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//        salamla("Tuncay");
//    }
//
//    public static void salamla(String ad) {
//        System.out.println("Salam " + ad + " necesen?");
//    }
//}


//public class Main {
//
//    public static void salamla(String ad) {
//        System.out.println("Salam " + ad + " necesen?");
//    }
//
//    public static void main(String[] args) {
//        salamla("Elmir");
//    }
//}


//public class Main {
//    public static void birinci(){
//        System.out.println("Tuncay");
//    }
//
//    public static void ikinci(){
//        birinci();
//        birinci();
//        birinci();
//    }
//
//    public static void main(String[] args) {
//        ikinci();
//    }
//}

//
//
//public class Main {
//    public static void salamla(String s){
//        System.out.println("Salam " + s + " necesen?");
//    }
//
//    public static void main(String[] args) {
//        salamla("Tuncay");
//    }
//}


//public class Main {
//  public static void salamla(String s) {
//      System.out.println("Salam" + s + "necesen?");
//  }
//
//
//  public static void main(String[] args) {
//        salamla("Tuncay");
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//
//    String ad = "Tuncay";
//    int yas = 27;
//        System.out.println("Adim " + ad + " yasim " + yas + ":" );
//
//    int a = 10;
//    int b = 3;
//    int result = a / b;
//        System.out.println(result);
//
//    }
//}


//
//public class Main {
//    public static void main(String[] args) {
//        System.out.println(vurma(3,7));
//    }
//
//    public static int vurma(int a, int b) {
//        return a * b;
//    }
//}


//
//public class Main {
//    public static void main(String[] args) {
//        int[] arr = {10, 20, 30, 40, 50};
//        for (int i = 0; i < arr.length; i++){
//            System.out.println(arr[i]);
//        }
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//      Car masin1 = new Car();
//      masin1.marka = "mercedes";
//      masin1.reng = "qara";
//
//        System.out.println(masin1.marka);
//        System.out.println(masin1.reng);
//    }
//
//}
//
//class Car{
//    String marka;
//    String reng;
//
//}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        System.out.println( "Xos geldin: " + name);
//
//    }
//}
//


//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Adınızı daxil edin: ");
//        String name = sc.nextLine();
//        System.out.println("Soyadınızı daxil edin: ");
//        String surname = sc.nextLine();
//        System.out.println("Yaşınızı daxil edin: ");
//        int age = sc.nextInt();
//        System.out.println("Xoş gəldiniz " + name + " " +
//                surname + " sizin " + age + " yaşınız var");
//
//    }
//}
//


import java.lang.classfile.instruction.SwitchCase;
import java.sql.SQLOutput;
import java.util.Scanner;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//
//    int i = 1;
//    while (i != 0){
//        System.out.println();
//        i++;
//    }
//
//
//        System.out.println("1-ci ededi daxil edin");
//        int num1 = sc.nextInt();
//
//        System.out.println("emeliyyat daxil edin, +,-,*,/");
//        String opr = sc.next();
//
//        System.out.println("2-ci ededi daxil edin");
//        int num2 = sc.nextInt();
//
//
//
//        if (opr.equals("+")){
//            System.out.println( "netice: " + (num1+ num2));
//        }
//        if (opr.equals("-")){
//            System.out.println( "netice: " + (num1 - num2));
//        }
//        if (opr.equals("*")){
//            System.out.println( "netice: " + (num1 * num2));
//        }
//        if (opr.equals("/")){
//            System.out.println( "netice: " + (num1 / num2));
//        }
//
//    }
//}
//


//3 reqemli illuzyon@
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("3 reqemli bir eded tutun:");
//        System.out.println("tersini cixin:");
//        System.out.println("sonuncu reqemini yazin:");
//        int num = sc.nextInt();
//
//        if(num == 1){
//            System.out.println("tutduqunuz eded: " + (198));
//        }
//        if(num == 2){
//            System.out.println((297));
//        }
//        if(num == 3){
//            System.out.println("tutduqunuz eded: " + (693));
//        }
//        if(num == 4){
//            System.out.println("tutduqunuz eded: " + (594));
//        }
//        if(num == 5){
//            System.out.println("tutduqunuz eded: " + (495));
//
//        } if(num == 6){
//            System.out.println("tutduqunuz eded: " + (396));
//
//        } if(num == 7){
//            System.out.println("tutduqunuz eded: " + (792));
//        }
//        if(num == 8){
//            System.out.println("tutduqunuz eded: " + (891));
//        }
//        if(num == 9){
//            System.out.println("tutduqunuz eded: " + (99));
//        }
//
//    }
//}
//
//


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Meblegi daxil edin:");
//        double num = sc.nextInt();
//        System.out.println("endirimi daxil edin");
//        int y = sc.nextInt();
//        double x = (num * y / 100);
//        double result = num - x;
//
//        System.out.println(y +  " % endirime gore qiymet:" + result + " AZN");
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//
//        int sum = 0;
//
//        for(int i = 0; i < 100; i++){
//            System.out.println(sum = sum + i);
//        }
//
//    }
//}
import java.util.Scanner;


//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        while (true) {
//            System.out.println("1-ci ededi daxil edin (0 yazsan proqram dayanar):");
//            int num1 = sc.nextInt();
//
//            if (num1 == 0) {
//                System.out.println("Proqram dayandirildi.");
//                break;
//            }
//
//            System.out.println("Emeliyyat daxil edin (+, -, *, /):");
//            String opr = sc.next();
//
//            System.out.println("2-ci ededi daxil edin:");
//            int num2 = sc.nextInt();
//
//            if (opr.equals("+")) {
//                System.out.println("Netice: " + (num1 + num2));
//            } else if (opr.equals("-")) {
//                System.out.println("Netice: " + (num1 - num2));
//            } else if (opr.equals("*")) {
//                System.out.println("Netice: " + (num1 * num2));
//            } else if (opr.equals("/")) {
//                if (num2 != 0) {
//                    System.out.println("Netice: " + (num1 / num2));
//                } else {
//                    System.out.println("0-a bolmek olmaz!");
//                }
//            }
//        }
//    }
//}
//


//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Birinci ededi daxil edin:");
//        Scanner sc = new Scanner(System.in);
//        int num1 = sc.nextInt();
//        System.out.println("Ikinci ededi daxil edin");
//        int num2 = sc.nextInt();
//        boolean result = num1 == num2;
//        System.out.println(result);
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        System.out.println("1ci ededi daxil edin");
//        int num1 = sc.nextInt();
//        System.out.println("2ci ededi daxil edin");
//        int num2 = sc.nextInt();
//        System.out.println("3ci ededi daxil edin");
//        int num3 = sc.nextInt();
//        System.out.println("4ci ededi daxil edin");
//        int num4 = sc.nextInt();
//        System.out.println("5ci ededi daxil edin");
//        int num5 = sc.nextInt();
//        int sum = num1 + num2 + num3 + num4 + num5;
//        System.out.println("cemi :" + sum);
//        double result = (double) sum / 5;
//        System.out.println("ededi ortasi: " + result);
//
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("tevelludunuz daxil edin:");
//        int x = sc.nextInt();
//        int result = 2025 - x;
//        System.out.println("sizin yasiniz: " + result);
//
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Adinizi daxil edin:");
//        String name = sc.nextLine();
//        System.out.println("Soyadinizi daxil edin:");
//        String surname = sc.nextLine();
//        System.out.println("Yasinizi daxil edin:");
//        int age = sc.nextInt();
//        System.out.println("Sizin adiniz: " + name + " " + surname + " " + " yasiniz ise :" + age);
//    }
//}
//


//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Istifadeci adini daxil edin");
//        String name = sc.nextLine();
//        if(name.equals("Tuncay")){
//            System.out.println("Xos geldin " + name);
//        }else{
//            System.out.println("Istifadeci adi duzgun deyil");
//        }
//
//    }
//}






//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("eded daxil edin");
//        int num = sc.nextInt();
//
//        if (num % 3 == 0 && num % 4 == 0) {
//            System.out.println( num + " ededi hem 3e hem de 4 e qaliqsiz bolunur");
//        } else if(num % 3 == 0 ){
//            System.out.println("bu eded 3 e qaliqsiz bolunur");
//        }else if(num % 4 == 0){
//            System.out.println("bu eded 4 e qaliqsiz bolunur");
//        } else {
//            System.out.println( " bu eded 3 e ve 4 e qaliqli bolunur");
//
//        }
//    }
//}



public class Main {
    public static void main(String[] args) {
        String data1 = "tuncay_qurban";
        String data2 = "marvel999";
        Scanner sc = new Scanner(System.in);
        System.out.println("Username daxil edin:");
        String username = sc.nextLine();
        System.out.println("Password daxil edin:");
        String password = sc.nextLine();
        if(username.equals(data1) && password.equals(data2)){
            System.out.println("Web sayta xos geldiniz");
        }else{
            System.out.println("Username ya da passord yanlisdir!");
        }
    }
}








//public class Main {
//    public static void main(String[] args) {
//        System.out.println("necenci gun istediyinizi daxil edin:");
//        Scanner sc = new Scanner(System.in);
//        int day = sc.nextInt();

//
//        switch(day){
//            case 1:
//                System.out.println("siz Bazarertesini secdiniz.");
//                break;
//            case 2:
//                System.out.println("siz Cersenbe axsamini secdiniz.");
//                break;
//            case 3:
//                System.out.println("siz Cersenbeni secdiniz.");
//                break;
//            case 4:
//                System.out.println("siz Cumeaxsamini secdiniz.");
//                break;
//
//            case 5:
//                System.out.println("siz Cumeni secdiniz.");
//                break;
//            case 6:
//                System.out.println("siz Senbeni secdiniz.");
//                break;
//            case 7:
//                System.out.println("siz Bazar gununu secdiniz.");
//                break;
//            default:
//                System.out.println("siz duzgun hefte gunu secmediniz!");
//
//        }





