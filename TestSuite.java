import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
// This class is used to run all the test classes together as a test suite
@Suite
@SelectClasses({ DeckTest.class, PlayerTest.class, PackReaderTest.class, GameDriverTest.class })
public class TestSuite {
}
