import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryRankingTest {
    private InventoryRanking.Item item(int id, String name) {
        return new InventoryRanking.Item(id, name);
    }

    @Test void popularityThenNameThenId() {
        var a = item(4,"pen");
        var b = item(2,"pen");
        var c = item(1,"book");
        var d = item(5,"book");
        var e = item(3,"bag");
        assertEquals(List.of(c,d,b,a,e), InventoryRanking.rank(List.of(a,e,d,b,c)));
    }

    @Test void higherFrequencyWins() {
        var a = item(1,"a");
        var b = item(3,"z");
        var c = item(2,"z");
        assertEquals(List.of(c,b,a), InventoryRanking.rank(List.of(a,b,c)));
    }

    @Test void preserveInputAndReturnNewList() {
        var original = List.of(item(2,"z"), item(1,"a"));
        var input = new ArrayList<>(original);
        var result = InventoryRanking.rank(input);
        assertNotSame(input,result);
        assertEquals(original,input);
        assertEquals(List.of(original.get(1),original.get(0)),result);
    }

    @Test void emptyInput() {
        assertEquals(List.of(), InventoryRanking.rank(List.of()));
    }
}
