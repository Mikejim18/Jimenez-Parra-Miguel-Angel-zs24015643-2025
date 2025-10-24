import java.util.Scanner;
public class Valores{
	public static void main (String[]args){
	Scanner leer = new Scanner(System.in);

	int num1, num2, num3;
	System.out.println("Ingresa el primer número: ");
	num1 = leer.nextInt();
	System.out.println("Ingresa el segundo número: ");
	num2 = leer.nextInt();
	System.out.println("Ingresa el tercer número: ");
	num3 = leer.nextInt();
	leer.close();

	int mayor=Math.max(Math.max(num1, num2), num3);
	int menor=Math.min(Math.min(num1, num2), num3);
	int intermedio=num1+num2+num3-mayor-menor;
	
	System.out.println("El numero mayor es: " + mayor);
	System.out.println("El numero intermedio es: " + intermedio);
	System.out.println("El numero menor es: " + menor);
	}
}
	

	