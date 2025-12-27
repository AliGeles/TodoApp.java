import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Java Görev Yöneticisine Hoş Geldiniz ---");
        
        while (true) {
            System.out.println("\n1. Görevleri Listele\n2. Görev Ekle\n3. Görev Sil\n4. Çıkış");
            System.out.print("Seçiminiz: ");
            
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listTasks();
                    break;
                case "2":
                    addTask();
                    break;
                case "3":
                    removeTask();
                    break;
                case "4":
                    System.out.println("Uygulamadan çıkılıyor. İyi günler!");
                    return;
                default:
                    System.out.println("Geçersiz seçim, lütfen tekrar deneyin.");
            }
        }
    }

    private static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("\n[!] Listeniz şu an boş.");
        } else {
            System.out.println("\n--- GÖREVLERİNİZ ---");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    private static void addTask() {
        System.out.print("Eklenecek görevi yazın: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("[+] Görev başarıyla eklendi.");
    }

    private static void removeTask() {
        listTasks();
        if (!tasks.isEmpty()) {
            System.out.print("Silmek istediğiniz görevin numarasını yazın: ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                    System.out.println("[-] Görev silindi.");
                } else {
                    System.out.println("[!] Geçersiz numara.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Lütfen sadece sayı giriniz.");
            }
        }
    }
}
