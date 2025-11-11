package edu.seds562.wordfrequencycounter;

public class WordFrequencyCounter {
	public static void main(String[] args) {
		Text<Word> text = new Text<>();
		Dictionary<Word> dictionary = new Dictionary<>();
		
		RareWordsDictionary<Word> rare = new RareWordsDictionary<>();
		FrequentWordsDictionary<Word> frequent = new FrequentWordsDictionary<>();
		MostFrequentWordsDictionary<Word> most = new MostFrequentWordsDictionary<>();
		
		FileIO.readFile(text, dictionary);
		text.seperate(dictionary, rare, frequent, most);
		
		text.displayItems();
		rare.displayItems();
		frequent.displayItems();
		most.displayItems();
	}
}
