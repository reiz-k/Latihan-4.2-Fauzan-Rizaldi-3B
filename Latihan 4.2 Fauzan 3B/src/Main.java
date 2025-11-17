import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Stack<String> undoStack = new Stack<>();
        Stack<String> redoStack = new Stack<>();

        String text = "";
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n- MENU TEXT EDITOR -");
            System.out.println("1. Write (Tambah teks)");
            System.out.println("2. Undo (Membatalkan Tindakan");
            System.out.println("3. Redo (Mengembalikan Tindakan)");
            System.out.println("4. Show (Menampilkan)");
            System.out.println("5. Exit");
            System.out.print("Pilih menu: ");
            int menu = input.nextInt();
            input.nextLine();

            switch (menu) {

                case 1: // Write
                    System.out.print("Masukkan teks: ");
                    String newText = input.nextLine();
                    undoStack.push(text);
                    redoStack.clear();
                    text = text + newText;

                    System.out.println("Teks berhasil ditambahkan!");
                    break;

                case 2: // UNDO
                    if (undoStack.isEmpty()) {
                        System.out.println("Tidak ada yang bisa di-undo!");
                    } else {
                        redoStack.push(text);
                        text = undoStack.pop();
                        System.out.println("Undo berhasil!");
                    }
                    break;

                case 3: // REDO
                    if (redoStack.isEmpty()) {
                        System.out.println("Tidak ada yang bisa di-redo!");
                    } else {
                        undoStack.push(text);
                        text = redoStack.pop();
                        System.out.println("Redo berhasil!");
                    }
                    break;

                case 4: // SHOW
                    System.out.println("\n=== ISI TEKS SAAT INI ===");
                    System.out.println(text.isEmpty() ? "(kosong)" : text);
                    break;

                case 5:
                    System.out.println("Keluar program...");
                    return;

                default:
                    System.out.println("Menu tidak valid!");
            }
        }
    }
}
