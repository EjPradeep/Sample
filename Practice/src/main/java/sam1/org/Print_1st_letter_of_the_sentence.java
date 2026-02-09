package sam1.org;

import java.util.Scanner;

public class Print_1st_letter_of_the_sentence {

	public static void stringslip() {
		Scanner sen = new Scanner(System.in);
		System.out.println("Enter the sentence:");
		String letter = sen.nextLine().trim();

		String[] words = letter.split("\\s+");

		for (int i = 0; i < words.length; i++) {

			System.out.println(words[i].charAt(0));
           
			sen.close();
		}
	}

	public static void main(String[] args) {

		stringslip();
	}

}
