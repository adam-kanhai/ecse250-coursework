package ecse250.assignment2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ecse250.assignment2.Deck.PlayingCard;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class PublicTest {
    @Test
    @DisplayName("Test")
    void testClassNames() {
        assertTrue(true, "Test passed");
    }

    // starting conversion of A2_MinitesterSplit.java to JUnit tests
    @Test
    @DisplayName("AddCard_AllRef")
    void addCardAllRef() {
        Deck deck = new Deck();
        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1); // AC
        Deck.Card c2 = deck.new PlayingCard(Deck.suitsInOrder[0], 2); // 2C
        Deck.Card c3 = deck.new PlayingCard(Deck.suitsInOrder[0], 3); // 3C

        deck.addCard(c1);
        deck.addCard(c2);
        deck.addCard(c3);

        assertAll("Circular doubly linked list references should be correctly set up",
                () -> assertSame(c2, c1.next),
                () -> assertSame(c3, c1.prev),
                () -> assertSame(c3, c2.next),
                () -> assertSame(c1, c2.prev),
                () -> assertSame(c1, c3.next),
                () -> assertSame(c2, c3.prev)
        );
    }

    @Test
    @DisplayName("AddCard_CheckHead")
    void addCardCheckHead() {
        Deck deck = new Deck();
        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c8 = deck.new PlayingCard(Deck.suitsInOrder[0], 8); //8C
        deck.addCard(c1);
        deck.addCard(c8);
        Deck.Card head = deck.head;
        
        assertEquals(c1, head, "addCard should add the input card to the bottom of the deck.\n" +
                    "Expected head to be " + c1 + " but got " + head);
        
    }

    @Test
    @DisplayName("AddCard_Circular")
    void addCardCircular() {
        Deck deck = new Deck();
        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c2 = deck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c3 = deck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C
        Deck.Card c8 = deck.new PlayingCard(Deck.suitsInOrder[0], 8); //8C
        deck.addCard(c1);
        deck.addCard(c2);
        deck.addCard(c3);
        deck.addCard(c8);

        assertAll("Circular references should be correctly set up",
            () -> assertSame(c1.prev, c8),
            () -> assertSame(c8.next, c1)
        );
    }

    @Test
    @DisplayName("AddCard_NumOfCards")
    void addCardNumOfCards() {
        Deck deck = new Deck();
        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c2 = deck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c3 = deck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C
        Deck.Card d11 = deck.new PlayingCard(Deck.suitsInOrder[1], 11); //JD
        deck.addCard(c1);
        deck.addCard(c2);
        deck.addCard(d11);
        deck.addCard(c3);
        int expected = 4;
        int result = deck.numOfCards;

        assertEquals(expected, result);
    }


    @Test
    @DisplayName("AddCard_SingleCard")
    void addCardSingleCard() {
        Deck deck = new Deck();
        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        deck.addCard(c1);

        assertAll("Card references should be correctly set up when the deck contains only ONE card.",
            () -> assertSame(c1, c1.next),
            () -> assertSame(c1, c1.prev)
        );
    }

    @Test
    @DisplayName("DeepCopy_CheckRefs")
    void deepCopyCheckRefs() {
        HashSet<Deck.Card> cardSet = new HashSet<>();
        Deck deck = new Deck();
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[0], 1));
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[0], 3));
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[0], 5));
        cardSet.add(deck.new Joker("black"));
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[1], 2));
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[2], 4));
        cardSet.add(deck.new PlayingCard(Deck.suitsInOrder[3], 6));

        for(Deck.Card c: cardSet) {
            deck.addCard(c);
        }

        Deck copy = new Deck(deck); // should do a deep copy

        Deck.Card curr = copy.head;
        for (int i = 0; i < cardSet.size(); i++) {

            assertFalse(cardSet.contains(curr), "Deep copy must create new object.");
            curr = curr.next;
        }

    }

    @Test
    @DisplayName("DeepCopy_CircularNext")
    void deepCopyCircularNext() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck copy = new Deck(deck); // should do a deep copy

        Deck.Card cur = copy.head;
        for (int i = 0; i < cards.length; i++) {
            assertNotNull(cur, "Either head or one of the next pointers is null.");

            assertEquals(cards[i].getClass(), cur.getClass(),
                "The card at the next position of ." + i + " from head, has type: "
                    + cur.getClass().getName() + " but expected: " + cards[i].getClass().getName());

            if (cur instanceof Deck.PlayingCard) {
            assertEquals(cards[i].getValue(), cur.getValue(),
                "The card at the next position of ." + i + " from head must have value: "
                    + cards[i].getValue() + " but got: " + cur.getValue());
            } else {
            String cardColor = ((Deck.Joker) cards[i]).getColor();
            String curColor = ((Deck.Joker) cur).getColor();
            assertEquals(cardColor, curColor,
                "The joker card at the next position of ." + i + " from head must have color: "
                    + cardColor + " but got: " + curColor);
            }
            cur = cur.next;
        }

        assertSame(copy.head, cur, "The last card's next does not point to the head.");
    }

    @Test
    @DisplayName("DeepCopy_CircularPrev")
    void deepCopyCircularPrev() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck copy = new Deck(deck); // should do a deep copy

        Deck.Card cur = copy.head;
        for (int j = 0; j < cards.length; j++) {
            int i = Math.floorMod(-j, cards.length); // i goes to 0, n-1, n-2, ..., 1
            
            assertNotNull(cur, "Either head or one of the prev pointers is null.");

            assertEquals(cards[i].getClass(), cur.getClass(),
                "The card at the prev position of ." + j + " from head, has type: " + cur.getClass().getName() + " but expected: " + cards[i].getClass().getName());

            if (cur instanceof Deck.PlayingCard) {
                assertEquals(cards[i].getValue(), cur.getValue(),
                    "The card at the prev position of ." + j + " from head must have value: "
                        + cards[i].getValue() + " but got: " + cur.getValue());
            } else {
                String cardColor = ((Deck.Joker) cards[i]).getColor();
                String curColor = ((Deck.Joker) cur).getColor();
                assertEquals(cardColor, curColor,
                    "The joker card at the prev position of ." + j + " from head must have color: "
                        + cardColor + " but got: " + curColor);
            }
            cur = cur.prev;
        }

        assertEquals(cur, copy.head, "The last card's prev does not point to the head.");
    }

    @Test
    @DisplayName("LocateJoker_Test1")
    void locateJokerTest1() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c2 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C
        Deck.Card expected = tdeck.new Joker("red");

        tdeck.addCard(c1);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(expected);

        Deck.Card received = tdeck.locateJoker("red");

        assertEquals(expected, received, "The reference returned was incorrect." +
                    "Expected the card " + expected.toString() + " with reference " + expected.hashCode()
                    +" but instead got the card " + received + " with reference " + received.hashCode());
    }

    @Test 
    @DisplayName("LocateJoker_Test2")
    void locateJokerTest2() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c2 = tdeck.new Joker("red");
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c4 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C

        Deck.Card expected = tdeck.new Joker("black");

        tdeck.addCard(c1);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(c4);
        tdeck.addCard(expected);

        Deck.Card received = tdeck.locateJoker("black");
        assertEquals(expected, received, "The reference returned was incorrect." +
                    "Expected the card " + expected.toString() + " with reference " + expected.hashCode()
                    +" but instead got the card " + received + " with reference " + received.hashCode());
    }

    @Test 
    @DisplayName("LocateJoker_Test3")
    void locateJokerTest3() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card expected = tdeck.new Joker("red");
        Deck.Card c2 = tdeck.new Joker("black");
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c4 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C

        tdeck.addCard(c1);
        tdeck.addCard(expected);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(c4);


        Deck.Card received = tdeck.locateJoker("red");
        assertEquals(expected, received, "The reference returned was incorrect." +
                    "Expected the card " + expected.toString() + " with reference " + expected.hashCode()
                    +" but instead got the card " + received + " with reference " + received.hashCode());
    }

    @Test 
    @DisplayName("LookUpCard_Test1")
    void lookUpCardTest1() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card expected = tdeck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C

        tdeck.addCard(c1);
        tdeck.addCard(expected);
        tdeck.addCard(c3);

        Deck.Card received = tdeck.lookUpCard();

        assertEquals(expected, received, "The reference returned was incorrect. Expected the card " + expected.toString() + " with reference " + expected.hashCode()
                    +" but instead got the card " + received + " with reference " + received.hashCode());
    }

    @Test
    @DisplayName("LookUpCard_Test2")
    void lookUpCardTest2() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 6); //6C
        Deck.Card c2 = tdeck.new PlayingCard(Deck.suitsInOrder[1], 2); //2D
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 3); //3H
        Deck.Card c4 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 4); //4H
        Deck.Card c5 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 5); //5H
        Deck.Card c6 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 6); //6H
        Deck.Card expected = tdeck.new PlayingCard(Deck.suitsInOrder[2], 7); //7H
        Deck.Card c7 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 8); //8H
        Deck.Card c8 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 9); //9H

        tdeck.addCard(c1);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(c4);
        tdeck.addCard(c5);
        tdeck.addCard(c6);
        tdeck.addCard(expected);
        tdeck.addCard(c7);
        tdeck.addCard(c8);

        Deck.Card received = tdeck.lookUpCard();

        assertEquals(expected, received, "The reference returned was incorrect. Expected the card " + expected.toString() + " with reference " + expected.hashCode()
                    +" but instead got the card " + received + " with reference " + received.hashCode());
    }

    @Test
    @DisplayName("LookUpCard_Test3")
    void lookUpCardTest3() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 8); //6C
        Deck.Card c2 = tdeck.new PlayingCard(Deck.suitsInOrder[1], 2); //2D
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 3); //3H
        Deck.Card c4 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 4); //4H
        Deck.Card c5 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 5); //5H
        Deck.Card c6 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 6); //6H
        Deck.Card c7 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 7); //7H
        Deck.Card c8 = tdeck.new PlayingCard(Deck.suitsInOrder[2], 8); //8H
        Deck.Card c9 = tdeck.new Joker("red"); //JR

        tdeck.addCard(c1);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(c4);
        tdeck.addCard(c5);
        tdeck.addCard(c6);
        tdeck.addCard(c7);
        tdeck.addCard(c8);
        tdeck.addCard(c9);


        Deck.Card received = tdeck.lookUpCard();

        assertEquals(null, received, "Null should be returned if a Joker is not found.");
    }

    @Test
    @DisplayName("MoveCard_CheckNext1")
    void moveCardCheckNext1() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck.Card[] expected = new Deck.Card[]{
                cards[0], cards[1], cards[3], cards[4],
                cards[5], cards[2], cards[6]};

        deck.moveCard(cards[2], 3);

        Deck.Card cur = deck.head;
        for (int i = 0; i < expected.length; i++) {
            // System.out.println(cur);
            assertEquals(expected[i], cur, "Expect card: " + expected[i] + " but got: " + cur);
            cur = cur.next;
        }
    }

    @Test
    @DisplayName("MoveCard_CheckNext2")
    void moveCardCheckNext2() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck.Card[] expected = new Deck.Card[]{
                cards[0], cards[3], cards[1], cards[2],
                cards[4], cards[5], cards[6]};

        deck.moveCard(cards[3], 4);

        Deck.Card cur = deck.head;
        for (int i = 0; i < expected.length; i++) {
            // System.out.println(cur);
            assertEquals(expected[i], cur, "Expect card: " + expected[i] + " but got: " + cur);
            cur = cur.next;
        }
    }

    @Test 
    @DisplayName("MoveCard_CheckPrev1")
    void moveCardCheckPrev1() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck.Card[] expected = new Deck.Card[]{
                cards[0], cards[1], cards[3], cards[4],
                cards[5], cards[2], cards[6]};

        deck.moveCard(cards[2], 3);

        Deck.Card cur = deck.head;
        for (int j = 0; j < expected.length; j++) {
            int i = Math.floorMod(-j, expected.length); // i goes 0, n-1, n-2, ..., 1
            // System.out.println(cur);
            assertEquals(expected[i], cur, "Expect card: " + expected[i] + " but got: " + cur);
            cur = cur.prev;
        }
    }

    @Test 
    @DisplayName("MoveCard_CheckPrev2")
    void moveCardCheckPrev2() {
        Deck deck = new Deck();
        Deck.Card[] cards = new Deck.Card[]{
                deck.new PlayingCard(Deck.suitsInOrder[0], 1),
                deck.new PlayingCard(Deck.suitsInOrder[0], 3),
                deck.new PlayingCard(Deck.suitsInOrder[0], 5),
                deck.new Joker("black"),
                deck.new PlayingCard(Deck.suitsInOrder[1], 2),
                deck.new PlayingCard(Deck.suitsInOrder[2], 4),
                deck.new PlayingCard(Deck.suitsInOrder[3], 6)
        };

        for (Deck.Card c : cards) {
            deck.addCard(c);
        }

        Deck.Card[] expected = new Deck.Card[]{
                cards[0], cards[3], cards[1], cards[2],
                cards[4], cards[5], cards[6]};

        deck.moveCard(cards[3], 4);

        Deck.Card cur = deck.head;
        for (int j = 0; j < expected.length; j++) {
            int i = Math.floorMod(-j, expected.length); // i goes 0, n-1, n-2, ..., 1
            // System.out.println(cur);
            assertEquals(expected[i], cur, "Expect card: " + expected[i] + " but got: " + cur);
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("Deck_FourCardsFourSuits")
    void deckFourCardsFourSuits() {
        Deck d = new Deck(4, 4);

        String expectedCards = "AC 2C 3C 4C AD 2D 3D 4D AH 2H 3H 4H AS 2S 3S 4S RJ BJ ";
        String expectedReverse = "BJ RJ 4S 3S 2S AS 4H 3H 2H AH 4D 3D 2D AD 4C 3C 2C AC ";

        StringBuilder sb = new StringBuilder();
        Deck.Card curr = d.head;
        for (int i = 0; i < 18; i++) {
            sb.append(curr.toString() + " ");
            curr = curr.next;
        }
        assertEquals(curr, d.head, "Deck is not circular or extra cards were added.");
        String actualCards = sb.toString();

        sb.setLength(0);
        curr = d.head.prev;
        for (int i = 0; i < 18; i++) {
            sb.append(curr.toString() + " ");
            curr = curr.prev;
        }
        assertEquals(curr, d.head.prev, "Deck is not circular or extra cards were added.");
        String actualReverse = sb.toString();

        assertEquals(expectedCards, actualCards, "Deck is not correctly initialized.\n" +
                "Expected deck is " + expectedCards + "\nbut got " + actualCards);
        assertEquals(expectedReverse, actualReverse, "Deck is not correctly initialized.\n" +
                "Expected deck in reverse is " + expectedReverse + "\nbut got " + actualReverse);
    }

    @Test
    @DisplayName("Deck_IllegalCardsPerSuit - zero")
    void deckIllegalCardsPerSuitZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Deck(0, 4);
        }, "Should throw Illegal Argument Exception when cards per suit is 0");
    }

    @Test
    @DisplayName("Deck_IllegalCardsPerSuit - too many")
    void deckIllegalCardsPerSuitTooMany() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Deck(14, 4);
        }, "Should throw Illegal Argument Exception when cards per suit is too many");
    }

    @Test
    @DisplayName("Deck_IllegalNumSuits - zero")
    void deckIllegalNumSuitsZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Deck(13, 0);
        }, "Should throw Illegal Argument Exception when number of suits is 0");
    }

    @Test
    @DisplayName("Deck_IllegalNumSuits - too many")
    void deckIllegalNumSuitsTooMany() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Deck(13, 5);
        }, "Should throw Illegal Argument Exception when number of suits is too many");
    }

    @Test
    @DisplayName("Deck_NumOfCards")
    void deckNumOfCards() {
        Deck d = new Deck(5, 4);
        int expected = 5*4+2; // 22 cards
        int result = d.numOfCards;
        assertEquals(expected, result, "Expected numOfCards is " + expected + " but got " + result);
    }

    @Test
    @DisplayName("Deck_ThirteenCardsOneSuit")
    void deckThirteenCardsOneSuit() {
        Deck d = new Deck(13, 1);

        String expectedCards = "AC 2C 3C 4C 5C 6C 7C 8C 9C 10C JC QC KC RJ BJ ";
        String expectedReverse = "BJ RJ KC QC JC 10C 9C 8C 7C 6C 5C 4C 3C 2C AC ";

        StringBuilder sb = new StringBuilder();
        Deck.Card curr = d.head;
        for (int i = 0; i < 15; i++) {
            sb.append(curr.toString() + " ");
            curr = curr.next;
        }
        assertEquals(curr, d.head, "Deck is not circular or extra cards were added.");
        String actualCards = sb.toString();

        sb.setLength(0);
        curr = d.head.prev;
        for (int i = 0; i < 15; i++) {
            sb.append(curr.toString() + " ");
            curr = curr.prev;
        }
        assertEquals(curr, d.head.prev, "Deck is not circular or extra cards were added.");
        String actualReverse = sb.toString();

        assertEquals(expectedCards, actualCards, "Deck is not correctly initialized.\n" +
                "Expected deck is " + expectedCards + "\nbut got " + actualCards);
        assertEquals(expectedReverse, actualReverse, "Deck is not correctly initialized.\n" +
                "Expected deck in reverse is " + expectedReverse + "\nbut got " + actualReverse);
    }

    @Test
    @DisplayName("LocateJoker_Edge1")
    void locateJokerEdge1() {
        Deck tdeck = new Deck();
        Deck.Card received = tdeck.locateJoker("red");
        assertNull(received, "The reference returned was incorrect. Expected null to be returned" +
                "but got " + received);
    }

    @Test
    @DisplayName("LocateJoker_Edge2")
    void locateJokerEdge2() {
        Deck tdeck = new Deck();
        Deck.Card c1 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 1); //AC
        Deck.Card c2 = tdeck.new Joker("black");
        Deck.Card c3 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 2); //2C
        Deck.Card c4 = tdeck.new PlayingCard(Deck.suitsInOrder[0], 3); //3C

        tdeck.addCard(c1);
        tdeck.addCard(c2);
        tdeck.addCard(c3);
        tdeck.addCard(c4);

        Deck.Card received = tdeck.locateJoker("red");

        assertNull(received, "The reference returned was incorrect. Expected null to be returned" +
                "but got " + received);
    }

    @Test
    @DisplayName("TripleCut_GeneralCase")
    void tripleCutGeneralCase() {
        Deck deck = new Deck();
        Deck.Card[] arrDeckResult = new Deck.Card[17];
        Deck.Card rj = deck.new Joker("red");
        Deck.Card bj = deck.new Joker("black");

        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            arrDeckResult[i+12] = card;
            deck.addCard(card);
        }
        deck.addCard(rj);
        arrDeckResult[5] = rj;
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[1], i+1);
            arrDeckResult[i+6] = card;
            deck.addCard(card);
        }
        deck.addCard(bj);
        arrDeckResult[11] = bj;
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[2], i+1);
            arrDeckResult[i] = card;
            deck.addCard(card);
        }

        deck.tripleCut(rj,bj);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 17; i++) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.next;
        }

        cur = deck.head.prev;
        for (int i = 16; i >= 0; i--) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("TripleCut_JokerHead")
    void tripleCutJokerHead() {
        Deck deck = new Deck();
        Deck.Card[] arrDeckResult = new Deck.Card[12];
        Deck.Card rj = deck.new Joker("red");
        Deck.Card bj = deck.new Joker("black");

        deck.addCard(rj);
        arrDeckResult[5] = rj;
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            arrDeckResult[i+6] = card;
            deck.addCard(card);
        }
        deck.addCard(bj);
        arrDeckResult[11] = bj;
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[1], i+1);
            arrDeckResult[i] = card;
            deck.addCard(card);
        }

        deck.tripleCut(rj, bj);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 12; i++) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when the head is a joker.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented when the head is a joker.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.next;
        }

        cur = deck.head.prev;
        for (int i = 11; i >= 0; i--) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when the head is a joker.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented when the head is a joker.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("TripleCut_JokerHeadAndTail")
    void tripleCutJokerHeadAndTail() {
        Deck deck = new Deck();
        Deck.Card[] arrDeckResult = new Deck.Card[7];
        Deck.Card rj = deck.new Joker("red");
        Deck.Card bj = deck.new Joker("black");

        arrDeckResult[0] = rj;
        deck.addCard(rj);
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            arrDeckResult[i+1] = card;
            deck.addCard(card);
        }
        arrDeckResult[6] = bj;
        deck.addCard(bj);

        deck.tripleCut(rj, bj);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 7; i++) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when the head and tail are both jokers.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented when the head and tail are both jokers.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.next;
        }

        cur = deck.head.prev;
        for (int i = 6; i >= 0; i--) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("TripleCut_JokerTail")
    void tripleCutJokerTail() {
        Deck deck = new Deck();
        Deck.Card[] arrDeckResult = new Deck.Card[12];
        Deck.Card rj = deck.new Joker("red");
        Deck.Card bj = deck.new Joker("black");

        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            arrDeckResult[i+7] = card;
            deck.addCard(card);
        }
        deck.addCard(rj);
        arrDeckResult[0] = rj;
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[1], i+1);
            arrDeckResult[i+1] = card;
            deck.addCard(card);
        }
        deck.addCard(bj);
        arrDeckResult[6] = bj;

        deck.tripleCut(rj, bj);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 12; i++) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when the tail is a joker.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented when the tail is a joker.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.next;
        }

        cur = deck.head.prev;
        for (int i = 11; i >= 0; i--) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when the tail is a joker.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            if (cur instanceof Deck.Joker){
                assertEquals(((Deck.Joker) cur).getColor(), ((Deck.Joker) expected).getColor(), "tripleCut is not correctly implemented when the tail is a joker.\n" +
                        "Expected joker at index " + i + " is " + expected + " but got " + cur);
            }
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("TripleCut_NewCard")
    void tripleCutNewCard() {
        Deck deck = new Deck();
        Set<Deck.Card> cardSet = new HashSet<>();
        Deck.Card rj = deck.new Joker("red");
        Deck.Card bj = deck.new Joker("black");

        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            cardSet.add(card);
            deck.addCard(card);
        }
        deck.addCard(rj);
        cardSet.add(rj);
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[1], i+1);
            cardSet.add(card);
            deck.addCard(card);
        }
        deck.addCard(bj);
        cardSet.add(bj);
        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[2], i+1);
            cardSet.add(card);
            deck.addCard(card);
        }

        deck.tripleCut(rj,bj);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 17; i++) {
            assertTrue(cardSet.contains(cur), "tripleCut should not create new cards.\n" +
                    "Card " + cur + " is not in the original deck.");
            cur = cur.next;
        }
        assertEquals(cur, deck.head, "tripleCut is not correctly implemented. " +
                "Tail does not connect to head or new cards were added.");
    }

    @Test
    @DisplayName("TripleCut_PlayingCard")
    void tripleCutPlayingCard() {
        Deck deck = new Deck();
        Deck.Card[] arrDeckResult = new Deck.Card[5];

        for (int i = 0; i < 5; i++) {
            Deck.Card card = deck.new PlayingCard(Deck.suitsInOrder[0], i+1);
            arrDeckResult[i] = card;
            deck.addCard(card);
        }
        Deck.Card c2 = arrDeckResult[1];
        Deck.Card c4 = arrDeckResult[3];

        Deck.Card temp = arrDeckResult[0];
        arrDeckResult[0] = arrDeckResult[4];
        arrDeckResult[4] = temp;

        deck.tripleCut(c2, c4);

        Deck.Card cur = deck.head;
        for (int i = 0; i < 5; i++) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when using playing cards as arguments.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            cur = cur.next;
        }

        cur = deck.head.prev;
        for (int i = 4; i >= 0; i--) {
            Deck.Card expected = arrDeckResult[i];
            assertEquals(expected.getValue(), cur.getValue(), "tripleCut is not correctly implemented when using playing cards as arguments.\n" +
                    "Expected card at index " + i + " is " + expected + " but got " + cur);
            cur = cur.prev;
        }
    }

    @Test
    @DisplayName("CountCut_Test1")
    void countCutTest1() {
        Deck deck = new Deck(13,4);
        Deck expected = new Deck(13,4);
        String deck_str = deck.toString();

        deck.countCut();

        Deck.Card h1 = deck.head;
        Deck.Card h2 = expected.head;

        assertEquals(h1.toString(), h2.toString(), "The head of the deck is not correct after countCut.\n" +
                "Expected head is " + h2 + " but got " + h1);

        Deck.Card c1 = h1.next;
        Deck.Card c2 = h2.next;

        while (c1 != h1 && c2 != h2){
            assertEquals(c1.getValue(), c2.getValue(), "Expected the deck to be " + expected + "\nbut instead got "
                    + deck +"\nThe original deck was " + deck_str);
            c1 = c1.next;
            c2 = c2.next;
        }
    }

    @Test
    @DisplayName("CountCut_Test2")
    void countCutTest2() {
        Deck deck = new Deck(5,2);
        Deck expected = new Deck(5,2);

        deck.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 1));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 1));

        String deck_str = deck.toString();

        deck.countCut();
        expected.countCut();

        Deck.Card h1 = deck.head;
        Deck.Card h2 = expected.head;

        assertEquals(h1.toString(), h2.toString(), "The head of the deck is not correct after countCut.\n" +
                "Expected head is " + h2 + " but got " + h1);

        Deck.Card c1 = h1.next;
        Deck.Card c2 = h2.next;

        while (c1 != h1 && c2 != h2){
            assertEquals(c1.getValue(), c2.getValue(), "Expected the deck to be " + expected + "\nbut instead got "
                    + deck +"\nThe original deck was " + deck_str);
            c1 = c1.next;
            c2 = c2.next;
        }
    }

    @Test
    @DisplayName("CountCut_Test3")
    void countCutTest3() {
        Deck deck = new Deck(4,2);
        Deck expected = new Deck(4,2);

        deck.addCard(deck.new PlayingCard(Deck.suitsInOrder[2], 7));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[2], 7));

        String deck_str = deck.toString();

        deck.countCut();
        expected.countCut();

        Deck.Card h1 = deck.head;
        Deck.Card h2 = expected.head;

        assertEquals(h1.toString(), h2.toString(), "The head of the deck is not correct after countCut.\n" +
                "Expected head is " + h2 + " but got " + h1);

        Deck.Card c1 = h1.next;
        Deck.Card c2 = h2.next;

        while (c1 != h1 && c2 != h2){
            assertEquals(c1.getValue(), c2.getValue(), "Expected the deck to be " + expected + "\nbut instead got "
                    + deck +"\nThe original deck was " + deck_str);
            c1 = c1.next;
            c2 = c2.next;
        }
    }

    @Test
    @DisplayName("CountCut_Test4")
    void countCutTest4() {
        Deck deck = new Deck();
        Deck expected = new Deck();

        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1);
        Deck.Card c2 = deck.new PlayingCard(Deck.suitsInOrder[0], 2);
        Deck.Card c3 = deck.new PlayingCard(Deck.suitsInOrder[0], 3);
        Deck.Card c4 = deck.new PlayingCard(Deck.suitsInOrder[0], 4);
        Deck.Card c5 = deck.new PlayingCard(Deck.suitsInOrder[0], 5);
        Deck.Card c7 = deck.new PlayingCard(Deck.suitsInOrder[0], 7);
        Deck.Card c8 = deck.new PlayingCard(Deck.suitsInOrder[0], 8);
        Deck.Card c9 = deck.new PlayingCard(Deck.suitsInOrder[0], 9);
        Deck.Card c10 = deck.new PlayingCard(Deck.suitsInOrder[0], 10);
        Deck.Card bottom = deck.new PlayingCard(Deck.suitsInOrder[0], 6);

        deck.addCard(c1);
        deck.addCard(c2);
        deck.addCard(c3);
        deck.addCard(c4);
        deck.addCard(c5);
        deck.addCard(c7);
        deck.addCard(c8);
        deck.addCard(c9);
        deck.addCard(c10);
        deck.addCard(bottom);

        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 1));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 2));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 3));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 4));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 5));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 7));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 8));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 9));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 10));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 6));

        String deck_str = deck.toString();

        deck.countCut();
        expected.countCut();

        assertAll("Some of the nex/previous pointers were not setup correctly. ",
            () -> assertEquals(c10.next, c1, "c10's next pointer should point to c1 but it points to " + c10.next),
            () -> assertEquals(c1.prev, c10, "c1's previous pointer should point to c10 but it points to " + c1.prev),
            () -> assertEquals(c7.next, bottom, "c7's next pointer should point to bottom but it points to " + c7.next),
            () -> assertEquals(bottom.prev, c7, "bottom's previous pointer should point to c7 but it points to " + bottom.prev)
        );
    }

    @Test
    @DisplayName("CountCut_Test5")
    void countCutTest5() {
        Deck deck = new Deck();
        Deck expected = new Deck();

        Deck.Card c1 = deck.new PlayingCard(Deck.suitsInOrder[0], 1);
        Deck.Card c2 = deck.new PlayingCard(Deck.suitsInOrder[0], 2);
        Deck.Card c3 = deck.new PlayingCard(Deck.suitsInOrder[0], 3);
        Deck.Card c4 = deck.new PlayingCard(Deck.suitsInOrder[0], 4);
        Deck.Card c5 = deck.new PlayingCard(Deck.suitsInOrder[0], 5);
        Deck.Card c7 = deck.new PlayingCard(Deck.suitsInOrder[0], 7);
        Deck.Card c8 = deck.new PlayingCard(Deck.suitsInOrder[0], 8);
        Deck.Card c9 = deck.new PlayingCard(Deck.suitsInOrder[0], 9);
        Deck.Card c10 = deck.new PlayingCard(Deck.suitsInOrder[0], 10);
        Deck.Card bottom = deck.new PlayingCard(Deck.suitsInOrder[0], 6);

        deck.addCard(c1);
        deck.addCard(c2);
        deck.addCard(c3);
        deck.addCard(c4);
        deck.addCard(c5);
        deck.addCard(c7);
        deck.addCard(c8);
        deck.addCard(c9);
        deck.addCard(c10);
        deck.addCard(bottom);

        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 1));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 2));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 3));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 4));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 5));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 7));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 8));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 9));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 10));
        expected.addCard(deck.new PlayingCard(Deck.suitsInOrder[0], 6));

        String deck_str = deck.toString();

        deck.countCut();
        expected.countCut();

        assertAll("Some of the nex/previous pointers were not setup correctly. ",
            () -> assertEquals(c8, deck.head, "c8 should be the new head but it points to " + deck.head),
            () -> assertEquals(c8.prev, bottom, "c8's previous pointer should point to bottom but it points to " + c8.prev),
            () -> assertEquals(bottom.next, c8, "bottom's next pointer should point to c8 but it points to " + bottom.next)
        );
    }

    @Test
    @DisplayName("GenerateNKS_Test1")
    void generateNKS_Test1() {
       Deck deck = new Deck(13,4);

        int[] expected = {4,49,10,24};
        int recieved;
        String deck_str = deck.toString();

        for(int i =0; i<expected.length ; ++i)
        {
            recieved = deck.generateNextKeystreamValue();
            int index = i +1;
            assertEquals(expected[i], recieved, "Expected the " + index + " key in the stream to be "
                    + expected[i] +" but instead got " + recieved + ". \nThe deck used is " + deck_str);
        }
    }

}
