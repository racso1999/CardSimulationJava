import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("PackReaderTest")
public class PackReaderTest {

    @Test
    void testValidPack() throws IOException { // test that checkPack returns true for a valid pack file with the correct number of cards and valid integer values
        Path packPath = Files.createTempFile("valid-pack", ".txt");
        Files.write(packPath, List.of("1", "2", "3", "4", "5", "6", "7", "8"));

        boolean isValid = PackReader.checkPack(1, packPath.toFile());

        assertTrue(isValid);
    }

    @Test
    void testNegativeValue() throws IOException { // test that checkPack returns false for a pack file that contains a negative integer value
        Path packPath = Files.createTempFile("negative-pack", ".txt");
        Files.write(packPath, List.of("1", "2", "-3", "4", "5", "6", "7", "8"));

        boolean isValid = PackReader.checkPack(1, packPath.toFile());

        assertFalse(isValid);
    }

    @Test
    void testFloatValue() throws IOException { // test that checkPack returns false for a pack file that contains a non-integer value (e.g. a float)
        Path packPath = Files.createTempFile("float-pack", ".txt");
        Files.write(packPath, List.of("1", "2.5", "3", "4", "5", "6", "7", "8"));

        boolean isValid = PackReader.checkPack(1, packPath.toFile());

        assertFalse(isValid);
    }

    @Test
    void testLetterValue() throws IOException { // test that checkPack returns false for a pack file that contains a non-integer value (e.g. a letter)
        Path packPath = Files.createTempFile("letter-pack", ".txt");
        Files.write(packPath, List.of("1", "A", "3", "4", "5", "6", "7", "8"));

        boolean isValid = PackReader.checkPack(1, packPath.toFile());

        assertFalse(isValid);
    }

    @Test
    void testPackTooSmall() throws IOException { // test that checkPack returns false for a pack file that is too small
        Path packPath = Files.createTempFile("small-pack", ".txt");
        Files.write(packPath, List.of(
            "1", "2", "3", "4", "5", "6", "7", "8",
            "9", "10", "11", "12", "13", "14", "15"
        ));

        boolean isValid = PackReader.checkPack(2, packPath.toFile());

        assertFalse(isValid);
    }

    @Test
    void testPackTooLarge() throws IOException { // test that checkPack returns false for a pack file that is too large
        Path packPath = Files.createTempFile("large-pack", ".txt");
        Files.write(packPath, List.of(
            "1", "2", "3", "4", "5", "6", "7", "8",
            "9", "10", "11", "12", "13", "14", "15", "16", "17"
        ));

        boolean isValid = PackReader.checkPack(2, packPath.toFile());

        assertFalse(isValid);
    }

    @Test
    void testArrayCreation() throws IOException { // test that readPack correctly reads a valid pack file and returns an array of integers with the correct values
        Path packPath = Files.createTempFile("read-pack", ".txt");
        Files.write(packPath, List.of("1", "2", "3", "4", "5", "6", "7", "8"));

        int[] pack = PackReader.readPack(1, packPath.toFile());

        assertArrayEquals(new int[] { 1, 2, 3, 4, 5, 6, 7, 8 }, pack);
    }

    @Test
    void testMissingFile() { // test that checkPack returns false when the specified pack file does not exist
        File missingFile = new File("this-file-should-not-exist-12345.txt");

        boolean isValid = PackReader.checkPack(1, missingFile);

        assertFalse(isValid);
    }
}
