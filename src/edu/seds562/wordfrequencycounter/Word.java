package edu.seds562.wordfrequencycounter;

public class Word {
	private String content;
	private int length;
	
	public Word(String content) {
		this.content = content;
		this.length = content.length();
	}
	
	public String getContent() {
		return content;
	}
	
	public void setContent(String content) {
		this.content = content;
	}
	
	public int getLength() {
		return length;
	}
	
	public String toString() {
		return content;
	}
	
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Word w = (Word) obj;
		return content.equals(w.content);
	}
}
