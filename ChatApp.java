package Modul;

import java.io.*;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatApp {
    private static final Logger LOGGER = Logger.getLogger(ChatApp.class.getName());
    public static void main(String[] args) throws IOException {
        LOGGER.info("Ma'lumotlarni kiriting:");
        System.out.print("Email:");
        Scanner scanner=new Scanner(System.in);
        String email= scanner.nextLine();
        System.out.print("Parol:");
        String parol= scanner.nextLine();
        Pattern pattern=Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
        Pattern pattern1=Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,}$");
        Matcher matcher=pattern.matcher(email);
        Matcher matcher1=pattern1.matcher(parol);
        File file=new File("info1.txt");
        if (!matcher.matches()) {
            LOGGER.info("Email formati noto'g'ri!");
            return;
        }
        if (!matcher1.matches()) {
           LOGGER.info("Parol 8 ta belgidan kam bo‘lmasin va harflar katta-kichik + raqam bo‘lsin!");
            return;
        }
        boolean mavjud = false;
        if (file.exists()) {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String satr;
            while ((satr = reader.readLine()) != null) {
                String[] data = satr.split(",");
                if (data.length == 2 && data[0].equals(email) && data[1].equals(parol)) {
                    mavjud = true;
                    break;
                }
            }
            reader.close();
        }
        if (mavjud) {
            LOGGER.info("Tizimga muvaffaqiyatli kirdingiz ✅");
        } else {
           LOGGER.info("Bunday foydalanuvchi topilmadi. Ro‘yxatdan o‘ting!");
            registratsiya(file);
        }
        
    }

    private static void registratsiya(File file) throws IOException {
        LocalDateTime localDateTime=LocalDateTime.now();
        LOGGER.info("REgistratsiya uchun ma'lumotlarni kiriting:");
        System.out.print("Email:");
        Scanner scanner=new Scanner(System.in);
        String email= scanner.nextLine();
        System.out.print("Parol:");
        String parol= scanner.nextLine();
        BufferedWriter br=new BufferedWriter(new FileWriter(file,true));
        br.write(email+","+parol+",vaqti:"+localDateTime);
        br.newLine();
        br.close();
        LOGGER.info("Ro'yxatdan muaffaqiyatli o'tdingiz");


    }
}
