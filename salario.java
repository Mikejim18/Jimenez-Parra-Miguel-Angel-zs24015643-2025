import java.util.Scanner;
public class salario{
	public static void main(String[]args){
	Scanner leer= new Scanner(System.in);
	System.out.println("Ingrese la categoría del empleado (1,2,3 o 4): ");
	int categoria= leer.nextInt();
	System.out.println("Ingrese el numero de horas trabajadas en el mes: ");
	int horasTrabajadas= leer.nextInt();
	leer.close();
	double salarioBase=0;
	switch (categoria){
	case 1:
	salarioBase=20000;
	break;
	case 2:
	salarioBase=15000;
	break;
	case 3:
	salarioBase=10000;
	break;
	case 4:
	salarioBase=7500;
	break;
	default:
	System.out.println("Categoria invalida");
	return;
	}
	double salarioMensual=salarioBase * horasTrabajadas;
	double descuentoSalud=salarioMensual * 0.072;
	double salarioDescontado=salarioMensual-descuentoSalud;
	
	if (salarioMensual<1000000){
	double subsidio = salarioMensual * 0.15;
	salarioDescontado+= subsidio;
	System.out.println("Se ha aplicado un subsidio de $" + subsidio);
	}
	
	System.out.println("Salario mensual: $" + salarioMensual);
	System.out.println("Descuento por salud: $" + descuentoSalud);
	System.out.println("Salario descontado; $" + salarioDescontado);
	}
}
	
	