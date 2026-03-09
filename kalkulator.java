class kalkulator {
	public static void main(String[] arg){
	
	operasi hitung = new operasi();
	int x = 10;
	int y = 3;
	
	hitung.penjumlahan(x,y);

	hitung.pengurangan(x,y);

	hitung.perkalian(x,y);

	hitung.pembagian(x,y);

	}
}

class operasi {
	void penjumlahan(int a, int b){
		int c=a+b;
		System.out.println("  " + a + " + " + b + " = " + c);
	}

	void pengurangan(int a, int b){
		int c=a-b;
		System.out.println("  " + a + " - " + b + " = " + c);
	}

	void perkalian(int a, int b){
		int c=a*b;
		System.out.println("  " + a + " x " + b + " = " + c);
	}

	void pembagian(int a, int b){
		if(b==0||a==0){
			System.out.println("  -- PEMBAGIAN TIDAK BISA MEMAKAI ANGKA 0");
		} else {
			double c=a;
			double d=b;
			double e=c/d;
			System.out.println("  " + a + " / " + b + " = " + e);
		}
	}
	
}

