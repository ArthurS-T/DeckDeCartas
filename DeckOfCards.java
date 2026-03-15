import java.util.Arrays;
import java.util.Random;

// Uma classe para representar um baralho de cartas, com métodos para criar, sacar, embaralhar e representar o baralho como uma string
public class DeckOfCards {

	// Cria um baralho de cartas com 'values' valores de carta diferentes e 'copies' de cada valor
	public static int[] createDeck(int values, int copies) {
		int size = values * copies;
		int[] deck = new int[size];
		for (int i = 0; i < values; i++) {
			for (int j = 0; j < copies; j++) {
				deck[i * copies + j] = i + 1;
			}
		}
		return deck;
	}

	// Saca uma única carta do baralho, retorna seu valor e a remove do baralho (define como 0)
	public static int draw(int[] deck) {
		for (int i = 0; i < deck.length; i++) {
			if (deck[i] != 0) {
				int value = deck[i];
				deck[i] = 0;
				return value;
			}
		}
		return 0;
	}

	// Saca 'n' cartas do baralho, retorna-as como um array
	public static int[] draw(int[] deck, int n) {
		int[] drawn = new int[n];
		for (int i = 0; i < n; i++) {
			int card = draw(deck);
			if (card == 0)
				break;
			drawn[i] = card;
		}
		return drawn;
	}

	// Conta cartas não-zero no baralho
	public static int totalCardsLeft(int[] deck) {
		int count = 0;
		for (int c : deck) {
			if (c != 0)
				count++;
		}
		return count;
	}

	// Coloca uma carta de volta no topo do baralho se bem-sucedido = true, false se o baralho está cheio
	public static boolean putOnTop(int[] deck, int c) {
		for (int i = deck.length - 1; i >= 0; i--) {
			if (deck[i] == 0) {
				deck[i] = c;
				return true;
			}
		}
		return false;
	}

	// Retorna uma representação em string do baralho
	public static String deckToString(int[] deck) {
		String cards = " ";
		int cardsLeft = totalCardsLeft(deck);
		for (int i = deck.length - cardsLeft; i < deck.length; i++) {
			if (deck[i] == 1) {
				cards += "A ";
			}
			if (deck[i] == 11) {
				cards += "J ";
			}
			if (deck[i] == 12) {
				cards += "Q ";
			}
			if (deck[i] == 13) {
				cards += "K ";
			}
			if (deck[i] != 1 && deck[i] != 11 && deck[i] != 12 && deck[i] != 13) {
				cards += deck[i] + " ";
			}
		}

		return cards;
	}

	// Deixa espaços em branco na frente se cartas estão faltando, depois embaralha as cartas restantes
	public static void shuffle(int[] deck, Random r) {
		int left = totalCardsLeft(deck);
		int startIndex = deck.length - left; // Onde as cartas devem começar

		// Coleta todas as cartas não-zero
		int[] cards = new int[left];
		int index = 0;
		for (int i = 0; i < deck.length; i++) {
			if (deck[i] != 0) {
				cards[index++] = deck[i];
			}
		}

		// Embaralha o array de cartas usando o algoritmo Fisher-Yates
		for (int i = cards.length - 1; i > 0; i--) {
			int j = r.nextInt(i + 1);
			int temp = cards[i];
			cards[i] = cards[j];
			cards[j] = temp;
		}

		// Coloca zeros na frente depois cartas embaralhadas depois
		for (int i = 0; i < startIndex; i++) {
			deck[i] = 0;
		}
		for (int i = 0; i < cards.length; i++) {
			deck[startIndex + i] = cards[i];
		}
	}
}