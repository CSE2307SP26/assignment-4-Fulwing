package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void NumberOfWordsReturnsZeroForEmptyChecker() {
		//1. Construct Object
		SpellChecker checker = new SpellChecker();

		//2. Call the method being tested
		int words = checker.getNumberOfWords();

		//3. use assertions to verify the expected results
		assertEquals(0, words);
	}

	@Test
	void addingNewWordIncreasesCountByOne() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");

		assertEquals(1, checker.getNumberOfWords());
	}

	@Test
	void addingDuplicateWordDoesNotChangeCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("cat");

		assertEquals(1, checker.getNumberOfWords());
	}

	@Test
	void correctlySpelledWordReturnsTrue() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");

		assertTrue(checker.isCorrectlySpelled("cat"));
	}

	@Test
	void incorrectlySpelledWordReturnsFalse() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");

		assertFalse(checker.isCorrectlySpelled("cot"));
	}

	@Test
	void spellCheckerIgnoresCase() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");

		assertTrue(checker.isCorrectlySpelled("CaT"));
	}

	@Test
	void suggestReturnsAlphabeticallyClosestWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("apple");
		checker.addWord("bank");
		checker.addWord("car");

		assertEquals("bank", checker.suggestWord("bamk"));
	}

	@Test
	void suggestReturnsOriginalIfAlreadyCorrect() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");

		assertEquals("bank", checker.suggestWord("bank"));
	}

	@Test
	void additionalFeatureRemovingWordDecreasesCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("dog");

		checker.removeWord("dog");

		assertEquals(1, checker.getNumberOfWords());
		assertFalse(checker.isCorrectlySpelled("dog"));
	}

	@Test
	void additionalFeatureClearRemovesAllWords() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("dog");

		checker.clear();

		assertEquals(0, checker.getNumberOfWords());
		assertFalse(checker.isCorrectlySpelled("cat"));
		assertFalse(checker.isCorrectlySpelled("dog"));
	}

}
