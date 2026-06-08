package login;


import java.time.LocalDateTime;
import java.util.Scanner;


public class Login {
    static final String Pasword = "5078585";
    static int error = 0;
    static LocalDateTime blocked = null;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            if (blocked != null && LocalDateTime.now().isBefore(blocked)) {
                System.out.println("siz bloklangansiz!");
                System.out.println("Qayta urinish vaqti: " + blocked);
                continue;
            }
            System.out.print("Parolni kiriting : ");
            String password = sc.nextLine();
            if (password.equals(Pasword)) {
                System.out.println("Tizimga kirdingiz");
                break;
            } else {
                error++;
                System.out.println(" error!");

                if (error >= 3) {
                    blocked = LocalDateTime.now().plusHours(1);
                    System.out.println("3 marta xato kiritildi!");
                    System.out.println(" 1 soatga bloklandi.");
                    error = 0;
                }
            }
        }

        sc.close();
    }
}

