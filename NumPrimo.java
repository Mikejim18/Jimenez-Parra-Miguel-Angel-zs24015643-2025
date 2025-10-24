import java.util.Scanner;
public class NumPrimo{ 
	public static void main(String[]args){
	Scanner leer = new Scanner(System.in);
		System.out.println("Ingresa un número: ");
		int N = leer.nextInt();
		leer.close();
		
		if(esPrimo(N)){
		System.out.println(+ N + " Es un número primo");
			
	}else{
		System.out.println(+ N +" No es un número primo.") ; 
		}
}	
	
public static boolean esPrimo(int n) {
	if(n<=1) {
		return false;
	}
	for (int i=2; i <=Math.sqrt(n); i++){
		if(n%i==0){
		return false;
		}
	}
	return true;
	}
}
