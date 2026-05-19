import java.util.Scanner;
import java.util.ArrayList;

public class RestoranApp {
	static class MenuItem {
		String nama;
		double harga;
		String kategori;
		
		public MenuItem(String nama, double harga, String kategori) {
			this.nama = nama;
			this.harga = harga;
			this.kategori = kategori;
		}
	}
	
	static ArrayList<MenuItem> daftarMenu = new ArrayList<>();
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		daftarMenu.add(new MenuItem("Nasi Padang", 25000, "Makanan"));
		daftarMenu.add(new MenuItem("Es Teh Manis", 5000, "Minuman"));
		
		while (true) {
			System.out.println("\n=== APLIKASI RESTORAN ===");
			System.out.println("1. Menu Pelanggan (Pesan Makanan)");
			System.out.println("2. Menu Pengelola (Manajemen Menu)");
			System.out.println("3. Keluar Aplikasi");
			System.out.println("Pilih Akses: ");
			
			String pilihan = scanner.nextLine();
			
			if (pilihan.equals("1")) {
				jalankanMenuPemesanan();
			} else if (pilihan.equals("2")) {
				jalankanMenuPengelola();
			} else if (pilihan.equals("3")) {
				System.out.println("Sistem Keluar. Terima Kasih.");
				break;
			} else {
				System.out.println("Pilihan Tidak Valid!");
			}
			
		}
	}
	
	static void jalankanMenuPengelola() {
		while (true) {
			System.out.println("\n--- MENU PENGELOLAAN ---");
			System.out.println("1. Tambah Menu Baru");
			System.out.println("2. Ubah Harga Menu");
			System.out.println("3. Hapus Menu");
			System.out.println("4. Kembali ke Menu Utama");
			System.out.println("Pilih Tindakan: ");
			
			String aksi = scanner.nextLine();
			
			if (aksi.equals("1")) {
				System.out.println("Nama Menu Baru: ");
				String nama = scanner.nextLine();
				System.out.println("Harga: ");
				double harga = Double.parseDouble(scanner.nextLine());
				System.out.println("Kategori (Makanan/Minuman): ");
				String kategori = scanner.nextLine();
				
				daftarMenu.add(new MenuItem(nama, harga, kategori));
				System.out.println("Menu berhasil ditambahkan!");
			} else if (aksi.equals("2")) {
				tampilkanDaftarMenu();
				System.out.print("Pilih nomor menu yang akan diubah harganya: ");
				int no = Integer.parseInt(scanner.nextLine()) -1;
				
				if (no >= 0 && no < daftarMenu.size()) {
					System.out.print("Masukkan Harga Baru: ");
					double hargaBaru = Double.parseDouble(scanner.nextLine());
					System.out.print("Apakah Anda yakin ingin mengubah harga? (Ya/Tidak): ");
					if (scanner.nextLine().equalsIgnoreCase("Ya")) {
						daftarMenu.get(no).harga = hargaBaru;
						System.out.println("Harga berhasil diperbarui!");
					} else {
						System.out.println("Prubahan dibatalkan");
					}
				}
				
			} else if (aksi.equals("3")) {
				tampilkanDaftarMenu();
				System.out.print("Pilih nomor menu yang akan dihapus: ");
				int no = Integer.parseInt(scanner.nextLine()) -1;
				
				if (no >= 0 && no < daftarMenu.size()) {
					System.out.print("Apakah Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");
					if (scanner.nextLine().equalsIgnoreCase("Ya")) {
						daftarMenu.remove(no);
						System.out.println("Menu berhasil dihapus!");
					} else {
						System.out.println("Penghapusan dibatalkan.");
					}
				}
			} else if (aksi.equals("4")) {
				break;
			}
		}
	}
	
	static void jalankanMenuPemesanan() {
		ArrayList<String> itemDipesan = new ArrayList<>();
		ArrayList<Integer> jumlahDipesan = new ArrayList<>();
		double totalBiayaAwal = 0;
		
		while (true) {
			tampilkanDaftarMenu();
			System.out.println("Ketik 'selesai' untuk mengakhiri pesanan.");
			System.out.print("Masukkan Nama Menu: ");
			String inputMenu = scanner.nextLine();
			
			if (inputMenu.equalsIgnoreCase("selesai")) break;
			
			MenuItem terpilih = null;
			for (MenuItem m : daftarMenu) {
				if (m.nama.equalsIgnoreCase(inputMenu)) {
					terpilih = m;
					break;
				}
			}
			
			if (terpilih != null) {
				System.out.print("Jumlah Pesanan: ");
				int jml = Integer.parseInt(scanner.nextLine());
				itemDipesan.add(terpilih.nama);
				jumlahDipesan.add(jml);
				totalBiayaAwal += (terpilih.harga * jml);
			} else {
				System.out.println("Menu tidak ditemukan, silakan input kembali.");
			}
		} 
		
		if (totalBiayaAwal > 0) cetakStruk(itemDipesan, jumlahDipesan, totalBiayaAwal);
	} 
	
	static void tampilkanDaftarMenu() {
		System.out.println("\nDAFTAR MENU RESTORAN:");
		for (int i = 0; i < daftarMenu.size(); i++) {
			MenuItem m = daftarMenu.get(i);
			System.out.println((i + 1) + ". " + m.nama + " | Rp" + (int)m.harga + "(" + m.kategori + ")");
		}
	}
	
	static void cetakStruk(ArrayList<String> nama, ArrayList<Integer> qty, double totalAwal) {
		double pajak = totalAwal * 0.10;
		double pelayanan = 20000;
		double diskon = 0;
		
		if (totalAwal > 100000) diskon = (totalAwal + pajak + pelayanan) * 0.10;
		double totalAkhir = totalAwal + pajak + pelayanan - diskon;
		
		System.out.println("\n========== STRUK PEMBAYARAN ==========");
		for (int i = 0; i < nama.size(); i++) {
			System.out.println(nama.get(i) + " x" + qty.get(i));
		}
		System.out.println("-------------------------------------");
		System.out.println("Subtotal       : Rp" + (int)totalAwal);
		System.out.println("Pajak (10%)    : Rp" + (int)pajak);
		System.out.println("Pelayanan      : Rp20.000");
		if (diskon > 0) System.out.println("Diskon (10%)	: -Rp" + (int)diskon);
		System.out.println("Total Bayar    : Rp" + (int)totalAkhir);
		System.out.println("====================================");
	}
	
}