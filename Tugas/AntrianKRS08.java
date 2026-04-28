package Tugas;
public class AntrianKRS08 {

    Mahasiswa08[] data;
    int front;
    int rear;
    int size;
    int max;
    int maxDPA;
    int sudahKRS;

    public AntrianKRS08 (int max, int maxDPA) {
        this.max      = max;
        this.maxDPA   = maxDPA;
        this.data     = new Mahasiswa08[max];
        this.front    = 0;
        this.rear     = -1;
        this.size     = 0;
        this.sudahKRS = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == max;
    }

    public void clearAntrian() {
        if (!isEmpty()) {
            front    = 0;
            rear     = -1;
            size     = 0;
            System.out.println("Antrian berhasil dikosongkan.");
        } else {
            System.out.println("Antrian sudah kosong.");
        }
    }

    public void tambahAntrian(Mahasiswa08 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh (maks " + max + "). Tidak dapat menambah mahasiswa.");
            return;
        }
        if (sudahKRS >= maxDPA) {
            System.out.println("DPA sudah menangani " + maxDPA + " mahasiswa. Tidak bisa menerima antrian baru.");
            return;
        }
        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;
        System.out.println(mhs.nama + " berhasil masuk ke antrian. (Posisi ke-" + size + ")");
    }

    public void panggilDua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong, tidak ada mahasiswa yang dipanggil.");
            return;
        }
        System.out.println("=== Memanggil 2 mahasiswa untuk proses KRS ===");
        int jumlahDipanggil = Math.min(2, size);
        for (int i = 0; i < jumlahDipanggil; i++) {
            if (sudahKRS >= maxDPA) {
                System.out.println("Kuota DPA (" + maxDPA + " mahasiswa) sudah terpenuhi.");
                break;
            }
            Mahasiswa08 mhs = data[front];
            front = (front + 1) % max;
            size--;
            sudahKRS++;
            System.out.print("  Dipanggil [" + sudahKRS + "]: ");
            mhs.tampilkanData();
        }
    }

    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("Daftar Semua Antrian:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % max;
            System.out.print("  " + (i + 1) + ". ");
            data[idx].tampilkanData();
        }
    }

    public void tampilkanDuaTerdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("2 Antrian Terdepan:");
        System.out.println("NIM - NAMA - PRODI - KELAS");
        int tampil = Math.min(2, size);
        for (int i = 0; i < tampil; i++) {
            int idx = (front + i) % max;
            System.out.print("  " + (i + 1) + ". ");
            data[idx].tampilkanData();
        }
    }

    public void lihatAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
        } else {
            System.out.print("Mahasiswa paling belakang: ");
            data[rear].tampilkanData();
        }
    }

    public void cetakJumlahAntrian() {
        System.out.println("Jumlah antrian saat ini: " + size);
    }

    public void cetakSudahKRS() {
        System.out.println("Jumlah mahasiswa yang sudah proses KRS: " + sudahKRS);
    }

    public void cetakBelumKRS() {
        System.out.println("Jumlah mahasiswa dalam antrian (belum proses KRS): " + size);
        int sisaKuotaDPA = maxDPA - sudahKRS;
        System.out.println("Sisa kuota DPA: " + sisaKuotaDPA + " mahasiswa");
    }
}