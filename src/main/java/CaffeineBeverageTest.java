import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class CaffeineBeverageTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
        outContent.reset();

    }

    @Test
    public void testCoffeePrepareRecipe() {
        Coffee coffee = new Coffee();
        coffee.prepareRecipe();

        String expected = String.join(System.lineSeparator(),
                "Boiling water",
                "Dripping Coffee through filter",
                "Pouring into cup",
                "Adding Sugar and Milk"
        ) + System.lineSeparator();

        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testTeaPrepareRecipe() {
        Tea tea = new Tea();
        tea.prepareRecipe();

        String expected = String.join(System.lineSeparator(),
                "Boiling water",
                "Steeping the tea",
                "Pouring into cup",
                "Adding Lemon"
        ) + System.lineSeparator();

        assertEquals(expected, outContent.toString());
    }
}
