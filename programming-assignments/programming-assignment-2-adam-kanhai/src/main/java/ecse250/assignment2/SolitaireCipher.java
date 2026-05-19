package ecse250.assignment2;

public class SolitaireCipher {
	public Deck key;

	public SolitaireCipher (Deck key) {

		this.key = new Deck(key); // deep copy of the deck
	}

	public int[] getKeystream(int size) {
		int[] keyStream = new int[size];
		for (int i = 0; i < size; i ++){
			keyStream[i] = key.generateNextKeystreamValue();
		}
		return keyStream;
	}

	public String encode(String msg) {
		String cleanMsg = "";

		for (int i = 0; i < msg.length(); i++) {
			char c = msg.charAt(i);

			if (Character.isLetter(c)) {
				cleanMsg += Character.toUpperCase(c);
			}
		}

		int[] keyStream = getKeystream(cleanMsg.length());
		String encode = "";
		for (int i = 0; i < cleanMsg.length(); i++) {
			char letter = cleanMsg.charAt(i);
			int letterValue = letter - 'A';
			int newValue = (letterValue + keyStream[i]) % 26;
			char newChar = (char) ('A' + newValue);
			encode += newChar;
		}
		return encode;
	}

	public String decode(String msg) {
		int[] keystream = getKeystream(msg.length());
		String decoded = "";
		for (int i = 0; i < msg.length(); i++) {
			char letter = msg.charAt(i);
			int letterValue = letter - 'A';
			int newValue = (letterValue - keystream[i] + 26) % 26;
			char newChar = (char) ('A' + newValue);
			decoded += newChar;
		}
		return decoded;
	}

}