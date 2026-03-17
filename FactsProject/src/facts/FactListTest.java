package facts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactListTest {

    private FactList factList;

    @BeforeEach
    void setUp() {
        factList = new FactList();

        Fact f1 = new Fact();
        f1.setAuthor("Albert Einstein");
        f1.setText("Imagination is more important than knowledge");
        f1.setType("Science");
        factList.set(f1);

        Fact f2 = new Fact();
        f2.setAuthor("Robert Glass");
        f2.setText("Facts about software engineering");
        f2.setType("Engineering");
        factList.set(f2);
    }

    // Test 1: Search by author - match found
    @Test
    void search_byAuthor_matchFound() {
        FactList result = factList.search("Einstein", FactSearchMode.AUTHOR_VAL);
        assertEquals(1, result.getSize());
        assertEquals("Albert Einstein", result.get(0).getAuthor());
    }

    // Test 2: Search by author - no match found
    @Test
    void search_byAuthor_noMatchFound() {
        FactList result = factList.search("zzznomatch", FactSearchMode.AUTHOR_VAL);
        assertEquals(0, result.getSize());
    }

    // Test 3: Search by text - match found
    @Test
    void search_byText_matchFound() {
        FactList result = factList.search("imagination", FactSearchMode.TEXT_VAL);
        assertEquals(1, result.getSize());
        assertEquals("Albert Einstein", result.get(0).getAuthor());
    }

    // Test 4: Search by type - match found
    @Test
    void search_byType_matchFound() {
        FactList result = factList.search("Engineering", FactSearchMode.TYPE_VAL);
        assertEquals(1, result.getSize());
        assertEquals("Robert Glass", result.get(0).getAuthor());
    }

    // Test 5: Search ALL mode - matches any field
    @Test
    void search_allMode_matchesAnyField() {
        FactList result = factList.search("Robert", FactSearchMode.ALL_VAL);
        assertEquals(1, result.getSize());
        assertEquals("Robert Glass", result.get(0).getAuthor());
    }

    // Test 6: Case insensitive search
    @Test
    void search_caseInsensitive_shouldStillMatch() {
        FactList result = factList.search("EINSTEIN", FactSearchMode.AUTHOR_VAL);
        assertEquals(1, result.getSize());
    }

    // Test 7: ALL mode returns multiple results
    @Test
    void search_allMode_returnsMultipleResults() {
        FactList result = factList.search("e", FactSearchMode.ALL_VAL);
        assertEquals(2, result.getSize());
    }

    // Invalid input: invalid mode number
    @Test
    void search_invalidMode_returnsNoResults() {
        FactList result = factList.search("Einstein", -1);
        assertEquals(0, result.getSize());
    }

    // Invalid input: null search string (documents the bug)
    @Test
    void search_nullString_throwsException() {
        assertThrows(NullPointerException.class, () -> {
            factList.search(null, FactSearchMode.AUTHOR_VAL);
        });
    }

    // Edge Case: Empty string matches everything
    @Test
    void search_emptyString_matchesAll() {
        FactList result = factList.search("", FactSearchMode.ALL_VAL);
        // indexOf("") always returns 0, so all facts match
        assertEquals(2, result.getSize());
    }

    // Edge Case: Search on empty FactList
    @Test
    void search_emptyList_returnsEmpty() {
        FactList emptyList = new FactList();
        FactList result = emptyList.search("Einstein", FactSearchMode.AUTHOR_VAL);
        assertEquals(0, result.getSize());
    }

}
