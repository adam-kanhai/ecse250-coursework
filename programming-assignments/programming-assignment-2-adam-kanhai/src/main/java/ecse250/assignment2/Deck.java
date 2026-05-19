package ecse250.assignment2;

import java.util.Random;

public class Deck {
	public static String[] suitsInOrder = {"clubs", "diamonds", "hearts", "spades"};
	public static Random gen = new Random();

	public int numOfCards; // contains the total number of cards in the deck
	public Card head; // contains a pointer to the card on the top of the deck


	public Deck(int numOfCardsPerSuit, int numOfSuits) {
		if (!(numOfCardsPerSuit <= 13 && numOfCardsPerSuit >= 1 &&
				numOfSuits <= suitsInOrder.length && numOfSuits >= 1)){
			throw new IllegalArgumentException("Invalid deck input! Too many suits or cards.");
		}
		Card prev_card = null;
		Joker bj = new Joker("black");
		Joker rj = new Joker("red");
		for (int suit = 0; suit < numOfSuits; suit++){
			for (int rank = 1; rank <= numOfCardsPerSuit; rank++){
				Card card = new PlayingCard(suitsInOrder[suit],rank );
				if (suit == 0 && rank == 1){
					head = card;
					card.prev = bj;
					bj.next = card;
				}
				else {
					prev_card.next = card;
					card.prev = prev_card;
				}
				prev_card = card;
				numOfCards ++;

			}
		}
		prev_card.next = rj;
		rj.prev = prev_card;
		rj.next = bj;
		bj.prev = rj;
		bj.next = head;
		head.prev = bj;
		numOfCards += 2;
	}

	public Deck(Deck d) {
		Card curr = d.head;
		Card prev_card = null;
		for (int i = 0; i < d.numOfCards; i++) {
			Card copy = curr.getCopy();
			if (prev_card == null) {
				head = copy;
			} else {
				prev_card.next = copy;
				copy.prev = prev_card;
			}
			prev_card = copy;
			numOfCards++;
			curr = curr.next;
		}
		prev_card.next = head;
		head.prev = prev_card;
	}

	public Deck() {}

	public void addCard(Card c) {
		if (numOfCards == 0) {
			head = c;
			c.next = c;
			c.prev = c;
		}
		else {
			Card tail = head.prev;
			tail.next = c;
			c.prev = tail;
			c.next = head;
			head.prev = c;
		}
		numOfCards++;
	}

	/*
	 * This method runs in O(n) and uses O(n) space, where n is the total
	 * number of cards in the deck.
	 */
	public void shuffle() {
		// if list is empty there's nothing to do
		if (this.head == null)
			return;

		Card[] nodes = new Card[this.numOfCards];

		// add all nodes
		Card curr = this.head;
		int k = 0;
		while(curr.next != this.head) {
			nodes[k] = curr;
			curr = curr.next;
			k++;
		}
		nodes[k] = curr;

		// Shuffle
		for (int i = nodes.length-1; i >0; i--) {
			int j = gen.nextInt(i + 1);
			Card selected = nodes[j];
			nodes[j] = nodes[i];
			nodes[i] = selected;
		}

		// fix pointers
		this.head = nodes[0];
		curr = this.head;
		for (int i=1; i<nodes.length; i++) {
			curr.next = nodes[i];
			nodes[i].prev = curr;
			curr = nodes[i];
		}

		curr.next = this.head;
		this.head.prev = curr;
	}


	public Joker locateJoker(String color) {
		Card curr = head;
		for (int i = 0; i < numOfCards; i++){
			if (curr instanceof Joker){
				if (((Joker) curr).redOrBlack.equals(color)){
					return (Joker) curr;
				}
			}
			curr = curr.next;
		}
		return null;
	}

	public void moveCard(Card c, int p) {
		c.prev.next = c.next;
		c.next.prev = c.prev;

		Card curr = c.next;
		for (int i = 1; i < p; i++) {
			curr = curr.next;
		}
		curr.next.prev = c;
		c.next = curr.next;
		curr.next = c;
		c.prev = curr;
	}

	public void tripleCut(Card firstCard, Card secondCard) {
		Card beforeFirst = firstCard.prev;
		Card afterSecond = secondCard.next;
		Card tail = head.prev;
		if (firstCard == head) {
			head = afterSecond;
			return;
		}
		if (secondCard == tail) {
			head = firstCard;
			return;
		}
		tail.next = firstCard;
		firstCard.prev = tail;
		secondCard.next = head;
		head.prev = secondCard;
		beforeFirst.next = afterSecond;
		afterSecond.prev = beforeFirst;
		head = afterSecond;
	}

	public void countCut() {
		int k = head.prev.getValue() % numOfCards;
		if (k == 0) {
			return;
		}
		if (k == numOfCards - 1){
			return;
		}
		Card tail = head.prev;
		Card curr = head;
		for (int i = 1; i < k; i++) {
			curr = curr.next;
		}
		Card newHead = curr.next;
		Card beforeTail = tail.prev;
		beforeTail.next = head;
		head.prev = beforeTail;
		curr.next = tail;
		tail.prev = curr;
		tail.next = newHead;
		newHead.prev = tail;
		head = newHead;
	}

	public Card lookUpCard() {
		int k = head.getValue();
		Card curr = head;
		for (int i = 0; i < k; i++){
			curr = curr.next;
		}
		if (curr instanceof Joker){
			return null;
		}
		return curr;
	}

	public int generateNextKeystreamValue() {
		Joker rj = locateJoker("red");
		moveCard(rj, 1);
		Joker bj = locateJoker("black");
		moveCard(bj, 2);
		Card curr = head;
		while (curr != rj && curr != bj) {
			curr = curr.next;
		}
		if (curr == rj) {
			tripleCut(rj, bj);
		} else {
			tripleCut(bj, rj);
		}
		countCut();
		Card keyCard = lookUpCard();
		if (keyCard == null) {
			return generateNextKeystreamValue();
		}
		return keyCard.getValue();
	}


	public abstract class Card {
		public Card next;
		public Card prev;

		public abstract Card getCopy();
		public abstract int getValue();

	}

	public class PlayingCard extends Card {
		public String suit;
		public int rank;

		public PlayingCard(String s, int r) {
			this.suit = s.toLowerCase();
			this.rank = r;
		}

		public String toString() {
			String info = "";
			if (this.rank == 1) {
				//info += "Ace";
				info += "A";
			} else if (this.rank > 10) {
				String[] cards = {"Jack", "Queen", "King"};
				//info += cards[this.rank - 11];
				info += cards[this.rank - 11].charAt(0);
			} else {
				info += this.rank;
			}
			//info += " of " + this.suit;
			info = (info + this.suit.charAt(0)).toUpperCase();
			return info;
		}

		public PlayingCard getCopy() {
			return new PlayingCard(this.suit, this.rank);
		}

		public int getValue() {
			int i;
			for (i = 0; i < suitsInOrder.length; i++) {
				if (this.suit.equals(suitsInOrder[i]))
					break;
			}

			return this.rank + 13*i;
		}

	}

	public class Joker extends Card{
		public String redOrBlack;

		public Joker(String c) {
			if (!c.equalsIgnoreCase("red") && !c.equalsIgnoreCase("black"))
				throw new IllegalArgumentException("Jokers can only be red or black");

			this.redOrBlack = c.toLowerCase();
		}

		public String toString() {
			//return this.redOrBlack + " Joker";
			return (this.redOrBlack.charAt(0) + "J").toUpperCase();
		}

		public Joker getCopy() {
			return new Joker(this.redOrBlack);
		}

		public int getValue() {
			return numOfCards - 1;
		}

		public String getColor() {
			return this.redOrBlack;
		}
	}

}