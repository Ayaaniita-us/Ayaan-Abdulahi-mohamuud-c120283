import java.util.Scanner;

public class EVCplus {

    static Scanner sc = new Scanner(System.in);

    static int pin = 1234;
    static double balance = 1000;

    static String[] menu = {
            "Itus Haraaga",
            "Kaarka Hadalka",
            "Bixi Biil",
            "U Wareeji EVC",
            "Bank",
            "Maareynta"
    };

    public static void main(String[] args) {

        System.out.println("===== EVC PLUS =====");

        System.out.print("Geli PIN-ka: ");
        int userPin = sc.nextInt();

        if (userPin != pin) {
            System.out.println("PIN-ka waa khalad.");
            return;
        }

        System.out.println("\n===== MENU =====");

        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]);
        }

        System.out.print("Dooro Adeeg: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                itusHaraaga();
                break;

            case 2:
                kaarkaHadalka();
                break;

            case 3:
                bixiBiil();
                break;

            case 4:
                uWareeji();
                break;

            case 5:
                bank();
                break;

            case 6:
                maareynta();
                break;

            default:
                System.out.println("Doorasho khaldan.");
        }

        System.out.println("\nMahadsanid isticmaalka EVC Plus.");
    }

    public static void itusHaraaga() {
        System.out.println("Haraagaagu waa $" + balance);
    }

    public static void kaarkaHadalka() {

        System.out.println("1. Ku Shubo Naftaada");
        System.out.println("2. Ugu Shub Qof Kale");

        System.out.print("Dooro: ");
        int x = sc.nextInt();

        System.out.print("Geli Lacagta: ");
        double lacag = sc.nextDouble();

        if (lacag <= balance) {

            balance -= lacag;

            if (x == 1)
                System.out.println("Waxaad ku shubatay $" + lacag);

            else if (x == 2) {

                System.out.print("Geli Number-ka: ");
                String num = sc.next();

                System.out.println("Waxaad ugu shubtay $" + lacag + " Number-ka " + num);
            }

            System.out.println("Haraaga Cusub: $" + balance);

        } else {

            System.out.println("Haraaga kuguma filna.");
        }
    }

    public static void bixiBiil() {

        System.out.println("1. Koronto");
        System.out.println("2. Biyo");
        System.out.println("3. Internet");

        System.out.print("Dooro: ");
        int x = sc.nextInt();

        System.out.print("Geli Lacagta: ");
        double lacag = sc.nextDouble();

        if (lacag <= balance) {

            balance -= lacag;

            System.out.println("Biilka waa la bixiyay.");
            System.out.println("Haraaga Cusub: $" + balance);

        } else {

            System.out.println("Haraaga kuguma filna.");
        }
    }

    public static void uWareeji() {

        System.out.print("Geli Number-ka: ");
        String number = sc.next();

        System.out.print("Geli Lacagta: ");
        double lacag = sc.nextDouble();

        if (lacag <= balance) {

            balance -= lacag;

            System.out.println("$" + lacag + " ayaa loo diray " + number);
            System.out.println("Haraaga Cusub: $" + balance);

        } else {

            System.out.println("Haraaga kuguma filna.");
        }
    }

    public static void bank() {

        System.out.println("1. Salaam Bank");
        System.out.println("2. Premier Bank");
        System.out.println("3. IBS Bank");

        System.out.print("Dooro Bank: ");
        int b = sc.nextInt();

        System.out.print("Geli Lacagta: ");
        double lacag = sc.nextDouble();

        if (lacag <= balance) {

            balance -= lacag;

            System.out.println("Lacagta waxaa loo wareejiyay Bankiga.");
            System.out.println("Haraaga Cusub: $" + balance);

        } else {

            System.out.println("Haraaga kuguma filna.");
        }
    }

    public static void maareynta() {

        System.out.println("1. Bedel PIN");
        System.out.println("2. Macluumaadka Akoonka");

        System.out.print("Dooro: ");
        int x = sc.nextInt();

        if (x == 1) {

            System.out.print("Geli PIN Cusub: ");
            pin = sc.nextInt();

            System.out.println("PIN-ka waa la bedelay.");

        } else if (x == 2) {

            System.out.println("Magaca: Mohamed");
            System.out.println("Nooca Akoonka: EVC Plus");
            System.out.println("Xaalada: Firfircoon");

        } else {

            System.out.println("Doorasho khaldan.");
        }
    }
}