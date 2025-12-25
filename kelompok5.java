import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


class Barang {
    String nama;
    double hargaSatuan;
    boolean isAktif; 

    public Barang(String nama, double hargaSatuan) {
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        this.isAktif = true; 
    }

    @Override
    public String toString() {
        String hargaRp = String.format("Rp%,.0f", hargaSatuan);
        String status = isAktif ? "Aktif" : "Non-Aktif"; 
        return String.format("   %-20s | %-12s | %s", nama, hargaRp, status);
    }
}


public class kelompok5 {

    private static Scanner scanner = new Scanner(System.in);
    
    // Data Sementara
    private static String namaPelanggan = ""; 
    private static ArrayList<Item> keranjangBelanja = new ArrayList<>(); 
    
    // Data
    private static HashMap<String, Barang> databaseBarang = new HashMap<>();
    private static ArrayList<RiwayatTransaksi> databaseHistory = new ArrayList<>();

    
    static class Item { 
        String nama;
        int jumlah;
        double hargaSatuan;
        double totalHarga;

        public Item(String nama, int jumlah, double hargaSatuan) {
            this.nama = nama;
            this.jumlah = jumlah;
            this.hargaSatuan = hargaSatuan;
            this.totalHarga = jumlah * hargaSatuan;
        }

        @Override
        public String toString() {
            String hargaRp = String.format("Rp%,.0f", hargaSatuan);
            String totalRp = String.format("Rp%,.0f", totalHarga);
            return String.format("   - %-20s | %d pcs | %s/pcs | Total: %s", 
                                 nama, jumlah, hargaRp, totalRp);
        }
    }

    
    static class RiwayatTransaksi {
        String tanggal;
        String namaPelanggan;
        ArrayList<Item> itemsDibeli;
        
        
        double subTotal;
        double diskon;
        String catatanDiskon;
        double pajak;
        double totalBayar;

        
        public RiwayatTransaksi(String namaPelanggan, ArrayList<Item> items, 
                                double subTotal, double diskon, String catatanDiskon, 
                                double pajak, double totalBayar) {
            
            this.tanggal = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
            this.namaPelanggan = namaPelanggan;
            this.itemsDibeli = new ArrayList<>(items); 
            
            
            this.subTotal = subTotal;
            this.diskon = diskon;
            this.catatanDiskon = catatanDiskon;
            this.pajak = pajak;
            this.totalBayar = totalBayar;
        }

        @Override
        public String toString() {
            return String.format("   [%s] %s", tanggal, namaPelanggan);
        }

       
        public void tampilkanDetailStruk() {
            System.out.println("\n==============================================");
            System.out.println("            STRUK BELANJA           "); 
            System.out.println("==============================================");
            System.out.println("   Waktu Transaksi : " + tanggal);
            System.out.println("   Pelanggan       : " + namaPelanggan);
            System.out.println("----------------------------------------------");
            System.out.println("   Detail Pembelian:");
            
            for (Item item : itemsDibeli) {
                System.out.println(item.toString());
            }
            
            System.out.println("----------------------------------------------");
            
            System.out.printf("   Subtotal        : Rp%,.0f\n", subTotal);
            System.out.printf("   Diskon (%s) : -Rp%,.0f\n", catatanDiskon, diskon);
            System.out.printf("   Pajak PPN (3%%) : +Rp%,.0f\n", pajak);
            System.out.println("----------------------------------------------");
            System.out.printf("   TOTAL BAYAR     : Rp%,.0f\n", totalBayar);
            System.out.println("==============================================\n");
        }
    }

    public static void main(String[] args) {
        
        inisialisasiDatabaseBarang();

        System.out.println("=========================================");
        System.out.println("   Selamat Datang di Sistem Kasir     ");
        System.out.println("       Minimarket Sederhana       ");
        System.out.println("=========================================");

        boolean isRunning = true;
        while (isRunning) {
            tampilkanMenuUtama();
            System.out.print("\n   Pilih menu (0-3) : "); 
            String pilihan = scanner.nextLine(); 

            switch (pilihan) {
                case "1": 
                    mulaiTransaksiBaru();
                    break;
                case "2": 
                    menuKelolaBarang();
                    break;
                case "3": 
                    tampilkanHistoryTransaksi();
                    break;
                case "0":
                    System.out.println("\n   Terima kasih telah menggunakan program ini.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("\n   [!] Pilihan tidak valid (0-3). Silakan coba lagi.");
                    break;
            }
        }
        scanner.close();
    }

    private static void inisialisasiDatabaseBarang() {
        databaseBarang.put("001", new Barang("Indomie Goreng", 3000));
        databaseBarang.put("002", new Barang("Teh Kotak 250ml", 3500));
        databaseBarang.put("003", new Barang("Aqua Botol 600ml", 4000));
        databaseBarang.put("004", new Barang("Silverqueen 65gr", 12500));
        databaseBarang.put("005", new Barang("Chitato Lite 68gr", 10500));
        databaseBarang.put("006", new Barang("Susu Ultra 250ml", 7000));
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n----------------- MENU UTAMA -----------------");
        System.out.println("   1. Mulai Transaksi");
        System.out.println("   2. Kelola Barang"); 
        System.out.println("   3. Lihat History Transaksi");
        System.out.println("   0. Keluar Program");
        System.out.println("----------------------------------------------");
    }

    private static void tampilkanDaftarBarang(boolean tunjukkanSemua) {
        System.out.println("\n--- [Daftar Barang] ---");
        System.out.println("-------------------------------------------------------------");
        System.out.println("   KODE | NAMA BARANG         | HARGA        | STATUS");
        System.out.println("-------------------------------------------------------------");
        
        if (databaseBarang.isEmpty()) {
            System.out.println("   (Database barang masih kosong)");
        } else {
            for (Map.Entry<String, Barang> entry : databaseBarang.entrySet()) {
                String kode = entry.getKey();
                Barang barang = entry.getValue();
                
                if (!tunjukkanSemua && !barang.isAktif) {
                    continue; 
                }

                String status = barang.isAktif ? "Aktif" : "Non-Aktif";
                System.out.printf("   %s   | %-20s | Rp%,-10.0f | %s\n", 
                                  kode, barang.nama, barang.hargaSatuan, status);
            }
        }
        System.out.println("-------------------------------------------------------------");
    }

    private static void mulaiTransaksiBaru() {
        System.out.println("\n--- [Mulai Transaksi Baru] ---");

        System.out.print("   Masukkan Nama Pelanggan : ");
        namaPelanggan = scanner.nextLine();
        
        while (namaPelanggan.trim().isEmpty()) {
             System.out.println("   [!] Nama pelanggan tidak boleh kosong.");
             System.out.print("   Masukkan Nama Pelanggan : ");
             namaPelanggan = scanner.nextLine();
        }

        tampilkanDaftarBarang(false); 

        System.out.println("\n   Mulai input barang belanja...");
        System.out.println("   (Ketik 'selesai' pada kode item untuk berhenti)");
        
        while (true) {
            System.out.print("\n   - Masukkan Kode Item : ");
            String kodeItem = scanner.nextLine();

            if (kodeItem.equalsIgnoreCase("selesai")) {
                break;
            }

            if (databaseBarang.containsKey(kodeItem)) {
                Barang barangDariDB = databaseBarang.get(kodeItem);

                if (!barangDariDB.isAktif) {
                    System.out.println("   [!] MAAF, Barang ini sedang NON-AKTIF (Tidak Dijual).");
                    continue; 
                }
                
                System.out.println("   - Nama Item       : " + barangDariDB.nama);
                System.out.printf("   - Harga Satuan    : Rp%,.0f\n", barangDariDB.hargaSatuan);
                
                int jumlah = 0;
                boolean inputJumlahValid = false;
                while (!inputJumlahValid) {
                    try {
                        System.out.print("   - Masukkan Jumlah   : ");
                        jumlah = Integer.parseInt(scanner.nextLine());
                        if (jumlah > 0) {
                            inputJumlahValid = true;
                        } else {
                            System.out.println("   [!] Jumlah harus lebih dari 0.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("   [!] Input jumlah tidak valid, harap masukkan angka.");
                    }
                }

                Item itemBaru = new Item(barangDariDB.nama, jumlah, barangDariDB.hargaSatuan);
                keranjangBelanja.add(itemBaru);
                System.out.println("   -> '" + itemBaru.nama + "' (x" + itemBaru.jumlah + ") berhasil ditambahkan.");

            } else {
                System.out.println("   [!] Kode barang '" + kodeItem + "' tidak ditemukan di database.");
            }
        } 
        
        System.out.println("\n   Selesai menambah barang.");

        if (keranjangBelanja.isEmpty()) {
            System.out.println("   [!] Transaksi dibatalkan. Tidak ada barang yang diinput.");
            keranjangBelanja.clear();
            namaPelanggan = "";
            return;
        }

        double subTotal = 0;
        for (Item item : keranjangBelanja) {
            subTotal += item.totalHarga;
        }

        double diskon = 0;
        String catatanDiskon = "0% (Belum capai minimum)";
        if (subTotal > 80000) { 
            diskon = subTotal * 0.10; 
            catatanDiskon = "10% (Pembelian > Rp80.000)";
        } else if (subTotal > 50000) {
            diskon = subTotal * 0.05; 
            catatanDiskon = "5% (Pembelian > Rp50.000)";
        }

        double subTotalSetelahDiskon = subTotal - diskon;
        double pajak = subTotalSetelahDiskon * 0.03; 
        double totalAkhir = subTotalSetelahDiskon + pajak;

        tampilkanRingkasan(subTotal, diskon, catatanDiskon, pajak, totalAkhir);
        
        // [UBAH] Mengirim SEMUA data ke History
        simpanKeHistory(subTotal, diskon, catatanDiskon, pajak, totalAkhir);
        
        keranjangBelanja.clear();
        namaPelanggan = "";
    }

    private static void menuKelolaBarang() {
        while (true) {
            System.out.println("\n--- [Menu: Kelola Barang] ---");
            System.out.println("   1. Tambah Barang Baru");
            System.out.println("   2. Lihat Semua Barang"); 
            System.out.println("   3. Ubah Data Barang");
            System.out.println("   4. Nonaktifkan/Aktifkan Barang");
            System.out.println("   0. Kembali ke Menu Utama");
            System.out.println("----------------------------------------");
            System.out.print("   Pilih sub-menu (0-4) : ");
            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    tambahBarangDatabase();
                    break;
                case "2":
                    tampilkanDaftarBarang(true); 
                    break;
                case "3":
                    ubahBarangDatabase();
                    break;
                case "4":
                    ubahStatusBarang(); 
                    break;
                case "0":
                    System.out.println("   Kembali ke Menu Utama...");
                    return; 
                default:
                    System.out.println("   [!] Pilihan sub-menu tidak valid.");
                    break;
            }
        }
    }

    private static void tambahBarangDatabase() {
        System.out.println("\n--- [Tambah Barang Baru] ---");
        System.out.print("   Masukkan Kode Barang Baru : ");
        String kode = scanner.nextLine();

        if (databaseBarang.containsKey(kode)) {
            System.out.println("   [!] Gagal! Kode barang '" + kode + "' sudah ada.");
            return;
        }

        System.out.print("   Masukkan Nama Barang      : ");
        String nama = scanner.nextLine();

        double harga = 0;
        boolean inputHargaValid = false;
        while (!inputHargaValid) {
            try {
                System.out.print("   Masukkan Harga Satuan   : ");
                harga = Double.parseDouble(scanner.nextLine());
                if (harga > 0) {
                    inputHargaValid = true;
                } else {
                    System.out.println("   [!] Harga harus lebih dari 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("   [!] Input harga tidak valid, harap masukkan angka.");
            }
        }

        Barang barangBaru = new Barang(nama, harga);
        databaseBarang.put(kode, barangBaru);
        System.out.println("   -> Barang '" + nama + "' berhasil ditambahkan (Status: Aktif).");
    }

    private static void ubahBarangDatabase() {
        System.out.println("\n--- [Ubah Data Barang] ---");
        tampilkanDaftarBarang(true); 
        
        System.out.print("\n   Masukkan Kode Barang yg Ingin Diubah : ");
        String kode = scanner.nextLine();

        if (!databaseBarang.containsKey(kode)) {
            System.out.println("   [!] Gagal! Kode barang '" + kode + "' tidak ditemukan.");
            return;
        }

        Barang barangLama = databaseBarang.get(kode);
        System.out.println("   Data Saat Ini:");
        System.out.printf("   - Nama   : %s\n", barangLama.nama);
        System.out.printf("   - Harga  : Rp%,.0f\n", barangLama.hargaSatuan);
        System.out.printf("   - Status : %s\n", (barangLama.isAktif ? "Aktif" : "Non-Aktif"));
        System.out.println("   (Kosongkan input jika tidak ingin mengubah data)");

        System.out.print("\n   Masukkan Nama Barang Baru : ");
        String namaBaru = scanner.nextLine();
        if (!namaBaru.isEmpty()) {
            barangLama.nama = namaBaru;
            System.out.println("   -> Nama barang diubah.");
        }

        boolean inputHargaValid = false;
        while (!inputHargaValid) {
            try {
                System.out.print("   Masukkan Harga Satuan Baru: ");
                String inputHarga = scanner.nextLine();
                
                if (inputHarga.isEmpty()) {
                    inputHargaValid = true; 
                } else {
                    double hargaBaru = Double.parseDouble(inputHarga);
                    if (hargaBaru > 0) {
                        barangLama.hargaSatuan = hargaBaru;
                        System.out.println("   -> Harga barang diubah.");
                        inputHargaValid = true;
                    } else {
                        System.out.println("   [!] Harga harus lebih dari 0.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("   [!] Input harga tidak valid, harap masukkan angka.");
            }
        }
        
        System.out.println("   -> Data barang '" + kode + "' berhasil diperbarui.");
    }

    private static void ubahStatusBarang() {
        System.out.println("\n--- [Atur Status Barang] ---");
        tampilkanDaftarBarang(true);

        System.out.print("\n   Masukkan Kode Barang : ");
        String kode = scanner.nextLine();

        if (!databaseBarang.containsKey(kode)) {
            System.out.println("   [!] Gagal! Kode barang '" + kode + "' tidak ditemukan.");
            return;
        }

        Barang barang = databaseBarang.get(kode);
        String statusSaatIni = barang.isAktif ? "Aktif" : "Non-Aktif";
        
        System.out.println("   Barang dipilih: " + barang.nama);
        System.out.println("   Status saat ini: " + statusSaatIni);
        
        System.out.print("   Ubah status menjadi kebalikannya? (y/n) : ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("y")) {
            barang.isAktif = !barang.isAktif;
            String statusBaru = barang.isAktif ? "Aktif" : "Non-Aktif";
            System.out.println("   -> Berhasil! Status barang sekarang: " + statusBaru);
        } else {
            System.out.println("   -> Perubahan status dibatalkan.");
        }
    }

    private static void tampilkanRingkasan(double subTotal, double diskon, String catatanDiskon, double pajak, double totalAkhir) {
        System.out.println("\n==============================================");
        System.out.println("            STRUK BELANJA MINIMARKET         ");
        System.out.println("==============================================");
        System.out.println("   Pelanggan       : " + namaPelanggan);
        System.out.println("   Tanggal         : " + java.time.LocalDate.now() + " " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));
        System.out.println("----------------------------------------------");
        System.out.println("   Detail Pembelian:");
        
        for (Item item : keranjangBelanja) {
            System.out.println(item.toString());
        }
        
        System.out.println("----------------------------------------------");
        System.out.printf("   Subtotal        : Rp%,.0f\n", subTotal);
        System.out.printf("   Diskon (%s) : -Rp%,.0f\n", catatanDiskon, diskon);
        System.out.printf("   Pajak PPN (3%%) : +Rp%,.0f\n", pajak);
        System.out.println("----------------------------------------------");
        System.out.printf("   TOTAL BAYAR     : Rp%,.0f\n", totalAkhir);
        System.out.println("==============================================");
        System.out.println("   Terima kasih, " + namaPelanggan + "!");
        System.out.println("   Selamat berbelanja kembali.");
        System.out.println("==============================================");
    }
    
    
    private static void simpanKeHistory(double subTotal, double diskon, String catatanDiskon, double pajak, double totalAkhir) {
        
        RiwayatTransaksi historyBaru = new RiwayatTransaksi(
            namaPelanggan, keranjangBelanja, subTotal, diskon, catatanDiskon, pajak, totalAkhir
        );
        databaseHistory.add(historyBaru);
        System.out.println("\n   [INFO] Transaksi berhasil disimpan ke History.");
    }

    private static void tampilkanHistoryTransaksi() {
        while (true) {
            System.out.println("\n==============================================");
            System.out.println("            RIWAYAT TRANSAKSI TOKO           ");
            System.out.println("==============================================");
            
            if (databaseHistory.isEmpty()) {
                System.out.println("   (Belum ada riwayat transaksi)");
                System.out.println("==============================================");
                return; 
            } else {
                for (int i = 0; i < databaseHistory.size(); i++) {
                    RiwayatTransaksi riwayat = databaseHistory.get(i);
                    System.out.println("   " + (i+1) + ". " + riwayat.toString());
                }
                System.out.println("==============================================");
                
                
                
                System.out.print("\n   Pilihan Anda : ");
                String input = scanner.nextLine();
                
                if (input.equals("0")) {
                    return; 
                }
                
                try {
                    int index = Integer.parseInt(input) - 1; 
                    
                    if (index >= 0 && index < databaseHistory.size()) {
                        RiwayatTransaksi transaksiDipilih = databaseHistory.get(index);
                        transaksiDipilih.tampilkanDetailStruk();
                        
                        System.out.print("   Tekan ENTER untuk kembali ke daftar history...");
                        scanner.nextLine();
                    } else {
                        System.out.println("   [!] Nomor tidak valid.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("   [!] Input harus berupa angka.");
                }
            }
        }
    }
}