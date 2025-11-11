package edu.seds562.wordfrequencycounter;

import java.io.File;
import java.util.Scanner;

public class FileIO {
	public static void readFile(Text<Word> text, Dictionary<Word> dictionary) {
		try {
			Scanner scanner = new Scanner(new File("text.txt"));
			while (scanner.hasNext()) {
				String token = scanner.next();
				token = token.replaceAll("[^a-zA-Z0-9]", "");
				if (token.isEmpty()) continue;
				Word word = new Word(token.toLowerCase());
				text.add(word);
				dictionary.add(word);
			}
			scanner.close();
		} catch(Exception e) {
			System.out.println("Error!");
		}
	}
}
