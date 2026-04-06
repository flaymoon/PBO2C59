import java.util.Scanner;

class BankAccount {
    private String namaPemilik;
    private double saldo;

    // Constructor
    public BankAccount(String namaPemilik, double saldoAwal) {
        this.namaPemilik = namaPemilik;
        this.saldo = saldoAwal;
    }

    // Method untuk menampilkan saldo
    public void tampilSaldo() {
        System.out.println("Nama Pemilik : " + namaPemilik);
        System.out.println("Saldo        : " + saldo);
    }

    // Method setor uang
    public void setor(double jumlah) {
        this.saldo += jumlah;
        System.out.println("Setor berhasil!");
    }

    // Method tarik uang
    public void tarik(double jumlah) {
        if (jumlah <= saldo) {
            this.saldo -= jumlah;
            System.out.println("Penarikan berhasil!");
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Pemilik: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Saldo Awal: ");
        double saldo = input.nextDouble();

        // Membuat objek menggunakan constructor
        BankAccount akun = new BankAccount(nama, saldo);

        int pilihan;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tampilkan Saldo");
            System.out.println("2. Setor");
            System.out.println("3. Tarik");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    akun.tampilSaldo();
                    break;
                case 2:
                    System.out.print("Jumlah setor: ");
                    double setor = input.nextDouble();
                    akun.setor(setor);
                    break;
                case 3:
                    System.out.print("Jumlah tarik: ");
                    double tarik = input.nextDouble();
                    akun.tarik(tarik);
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 4);

        input.close();
    }
}
