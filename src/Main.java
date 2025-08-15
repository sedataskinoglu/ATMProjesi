import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String username,password;
        int right =3;
        double bakiye = 1500.0;
        int select;

        Scanner sc = new Scanner(System.in);

        while (right>0){
            System.out.print("Kullanici adini giriniz:");
            username=sc.nextLine();
            System.out.print("sifre giriniz:");
            password=sc.nextLine();
            if(username.equals("patika") && password.equals("dev123")){
                System.out.println("Sisteme giriş yaptiniz.");
                do{
                System.out.println("1-para yatirma\n"+
                "2-para cekme\n"+
                "3-bakiye sorgulama\n"+
                "4-cikis yap");
                    System.out.print("lütfen yapmak istediginiz islemi seciniz.");
                select = sc.nextInt();

                switch (select){
                    case 1:
                        System.out.print("para miktari giriniz:");
                        int yatirilan = sc.nextInt();
                        bakiye += yatirilan;
                        break;
                    case 2:
                        System.out.print("para miktarini giriniz:");
                        int cekilen = sc.nextInt();
                        if(cekilen > bakiye){
                            System.out.println("yetersiz bakiye");
                        }else   bakiye -= cekilen;

                        break;
                    case 3:
                        System.out.println("Bakiyeniz:" +bakiye);
                        break;

                    default:
                        System.out.println("GECERLİ BİR SECİM YAPİNİZ!");

                }
                }while(select !=4);
                System.out.println("Tekrar bekleriz.");
                break;
            }else{
                right--;
                System.out.println("Hatali kullanici adi veya sifre tekrar deneyiniz.");
                if(right==0){
                    System.out.println("hesabiniz bloke olmustur.Lütfen banka ile iletisime geciniz.");
                }else System.out.println("kalan hakkınız:"+right);
            }
        }

    }
}