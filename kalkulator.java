//Risky Luthfan Maladzi A11.2022.14734
//9mar26 - 14:14 GMT+7

class matematika{
	public static void main(String[] arg){
		kalkulator hitung = new kalkulator();

		hitung.penjumlahan(10,5);
		hitung.pengurangan(10,5);
		hitung.perkalian(10,5);
		hitung.pembagian(0,9);
	}
}

class kalkulator{
	void penjumlahan(int a, int b){
		int c=a+b;
		System.out.println(" "+ a+ " + " +b +" = " +c);
	}

	void pengurangan(int a, int b){
		int c=a-b;
		System.out.println(" "+ a+ " - " +b +" = " +c);
	}

	void perkalian(int a, int b){
		int c=a*b;
		System.out.println(" "+ a+ " x " +b +" = " +c);
	}

	void pembagian(double a, double b){
		double c=a/b;
		System.out.println(" "+ a+ " / " +b +" = " +c);
	}
}
