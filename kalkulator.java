class kalkulator {
	public static void main(String[] arg){
	
	operasi hitung = new operasi();
	int x = 10;
	int y = 3;
	
	System.out.println("  " + x + " + " + y + " = " + hitung.penjumlahan(x,y));

	System.out.println("  " + x + " - " + y + " = " + hitung.pengurangan(x,y));

	System.out.println("  " + x + " x " + y + " = " + hitung.perkalian(x,y));

	System.out.println("  " + x + " / " + y + " = " + hitung.pembagian(x,y));

	}
}

class operasi {
	int penjumlahan(int a, int b){
		int c=a+b;
		return c;
	}

	int pengurangan(int a, int b){
		int c=a-b;
		return c;
	}

	int perkalian(int a, int b){
		int c=a*b;
		return c;
	}

	double pembagian(int a, int b){
		if(b==0){
			return 0;
		} else {
			double c=a;
			double d=b;
			double e=c/d;
			return e;
		}
	}
	
}
