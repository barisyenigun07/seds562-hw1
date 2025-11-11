package edu.seds562.wordfrequencycounter;

public class Text<Word> extends Bag<Word> {
	public void seperate(
			Dictionary<Word> dictionary, 
			RareWordsDictionary<Word> rareWordsDictionary,
			FrequentWordsDictionary<Word> frequentWordsDictionary,
			MostFrequentWordsDictionary<Word> mostFrequentWordsDictionary) {
		Word[] wordArr = this.toArray();
		
		for (Word word : wordArr) {
			int frequency = this.getFrequencyOf(word);
			
			if (frequency < 5) {
				if (!rareWordsDictionary.contains(word)) {
					rareWordsDictionary.add(word);
				}
			}
			
			else if (frequency >= 5 && frequency <= 8) {
				if (!frequentWordsDictionary.contains(word)) {
					frequentWordsDictionary.add(word);
				}
			}
			
			else {
				if (!mostFrequentWordsDictionary.contains(word)) {
					mostFrequentWordsDictionary.add(word);
				}
			}
		}
	}
}
