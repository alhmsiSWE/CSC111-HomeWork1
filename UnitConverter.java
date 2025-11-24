import java.util.Scanner;

public class UnitConverter {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		final float M_TO_FT = 3.28084f; // 1 m = 3.28084 ft
		final float FT_TO_M = 0.3048f; // 1 ft = 0.3048 m
		final float L_TO_GAL = 0.264172f; // 1 L = 0.264172 gal
		final float GAL_TO_L = 3.78541f; // 1 gal = 3.78541 L
		final float SAR_TO_USD = 0.2667f; // 1 SAR ≈ 0.2667 USD
		final float USD_TO_SAR = 3.75f; // 1 USD = 3.75 SAR

		float error = 0.001f; // small error to avoid floating point precision issues 

		System.out.print("Enter the units (m_ft, L_gal, SAR_USD): ");
		String units = input.nextLine().toLowerCase();

		if (!(units.equals("m_ft") || units.equals("l_gal") || units.equals("sar_usd"))) {
			System.out.println("Invalid operation");
		} 
		else {
			System.out.print("Enter two numbers: ");
			float first = input.nextFloat();
			float second = input.nextFloat();

			if (units.equals("m_ft")) {
				float secondInMeters = second * FT_TO_M; // to convert in to m

				if (Math.abs(first - secondInMeters) < error) {
					System.out.print( first + " m is equal to " + second + " ft");
				}
				  else if (first > secondInMeters) {
					System.out.print( first + " m is greater than " + secondInMeters + " m");
				} 
				else {
					System.out.print( second + " ft is greater than " + first * M_TO_FT + " ft");
				}
				
			} 
			  else if (units.equals("l_gal")) {
				  float secondInLiters = second * GAL_TO_L; // to convert gal in L
				if (Math.abs(first - secondInLiters) < error) {
					System.out.print(first + " L is equal to " + second + " gal");
				}
				  else if (first > secondInLiters) {
					System.out.print(first +" L is greater than " + secondInLiters + " L");
				} 
				else {
					System.out.print(second + " gal is greater than " + first * L_TO_GAL + " gal");
				}

			} 
			  else if (units.equals("sar_usd")) {
				  float secondInSAR = second * USD_TO_SAR; // to convert usd in sar
				if (Math.abs(first - secondInSAR) < error) {
					System.out.print(first + " SAR is equal to " + second + " USD");
				} 
				  else if (first > secondInSAR) {
					System.out.print(first + " SAR is greater than " + secondInSAR + " SAR");
				} 
				else {
					System.out.print(second + " USD is greater than " + first * SAR_TO_USD + " USD");
				}
			}
		}
	}
}
