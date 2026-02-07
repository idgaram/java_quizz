import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertTrue;

class QuestionServiceTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        // Redirect System.out to capture console output
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        // Restore original System.out
        System.setOut(originalOut);
    }

    @Test
    void testPlayerPerfectScore() {
        // Simulate User Input:
        // 1. "PLAYER" to start game
        // 2. Answers: 1, 2, 3, 4, 4 (All correct based on initQuestions)
        // 3. "EXIT" to close
        String input = "PLAYER\n1\n2\n3\n4\n4\nEXIT";
        Scanner mockScanner = new Scanner(input);

        QuestionService service = new QuestionService(mockScanner);
        service.displayQuestions();

        String output = outContent.toString();

        // Verify final score
        assertTrue(output.contains("Your final score is : 5/5"), "Score should be 5/5 for correct answers");
    }

    @Test
    void testPlayerZeroScore() {
        // Simulate User Input:
        // 1. "PLAYER"
        // 2. Answers: 2, 3, 4, 1, 1 (All incorrect)
        // 3. "EXIT"
        String input = "PLAYER\n2\n3\n4\n1\n1\nEXIT";
        Scanner mockScanner = new Scanner(input);

        QuestionService service = new QuestionService(mockScanner);
        service.displayQuestions();

        String output = outContent.toString();

        // Verify final score
        assertTrue(output.contains("Your final score is : 0/5"), "Score should be 0/5 for incorrect answers");
    }

    @Test
    void testExitImmediately() {
        // Simulate User Input:
        // 1. "EXIT"
        String input = "EXIT";
        Scanner mockScanner = new Scanner(input);

        QuestionService service = new QuestionService(mockScanner);
        service.displayQuestions();

        String output = outContent.toString();
        assertTrue(output.contains("thank you for coming bye"));
    }
}