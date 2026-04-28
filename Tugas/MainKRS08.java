package Tugas;

import java.util.Scanner;

public class MainKRS08 {

    public static void tampilkanMenu() {
        System.out.println("\n========================================");
        System.out.println("  Sistem Antrian Persetujuan KRS - DPA  ");
        System.out.println("========================================");
        System.out.println(" 1. Tambah Mahasiswa ke Antrian");
        System.out.println(" 2. Panggil 2 Mahasiswa untuk Proses KRS");
        System.out.println(" 3. Tampilkan Semua Antrian");
        System.out.println(" 4. Tampilkan 2 Antrian Terdepan");
        System.out.println(" 5. Tampilkan Antrian Paling Akhir");
        System.out.println(" 6. Cek Antrian Kosong");
        System.out.println(" 7. Cek Antrian Penuh");
        System.out.println(" 8. Kosongkan Antrian");
        System.out.println(" 9. Cetak Jumlah Antrian");
        System.out.println("10. Cetak Jumlah yang Sudah Proses KRS");
        System.out.println("11. Cetak Jumlah yang Belum Proses KRS");
        System.out.println(" 0. Keluar");
        System.out.println("----------------------------------------");
        System.out.print("Pilih menu: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS08 antrian = new AntrianKRS08 (10, 30);
        int pilihan;

        System.out.println("=== Program Antrian Persetujuan KRS ===");
        System.out.println("Kapasitas antrian: 10 | Maks DPA: 30 mahasiswa");

        do {
            tampilkanMenu();
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim   = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama  = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();
                    Mahasiswa08 mhs = new Mahasiswa08(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;
                case 2:
                    antrian.panggilDua();
                    break;
                case 3:
                    antrian.tampilkanSemua();
                    break;
                case 4:
                    antrian.tampilkanDuaTerdepan();
                    break;
                case 5:
                    antrian.lihatAkhir();
                    break;
                case 6:
                    if (antrian.isEmpty())
                        System.out.println("Antrian KOSONG.");
                    else
                        System.out.println("Antrian TIDAK kosong. Jumlah: " + antrian.size);
                    break;
                case 7:
                    if (antrian.isFull())
                        System.out.println("Antrian PENUH (" + antrian.max + "/" + antrian.max + ").");
                    else
                        System.out.println("Antrian belum penuh. Sisa slot: " + (antrian.max - antrian.size));
                    break;
                case 8:
                    antrian.clearAntrian();
                    break;
                case 9:
                    antrian.cetakJumlahAntrian();
                    break;
                case 10:
                    antrian.cetakSudahKRS();
                    break;
                case 11:
                    antrian.cetakBelumKRS();
                    break;
                case 0:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}