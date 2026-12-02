import org.example.TestFinder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestFinderTesting {

    private final TestFinder automaton = new TestFinder();
    @ParameterizedTest
    @CsvSource({
            "'', S0",
            "'abc', S0",
            "'TEST', F",
            "'abcTESTabc', F",
            "'T', S1",
            "'TE', S2",
            "'TES', S3",
            "'abcTES', S3",
            "'abcT', S1",
            "'abcTEabc', S0",
            "'abcTESabc', S0",
            "'test', S0",
            "'Test', S0",
            "'TEX', S0",
            "'TESE', S0",
            "'TESX', S0",
            "'TTEST', F",
            "'TETEST', F",
            "'TTE TEST', F",
            "'TESTTEST', F",
            "'TTTEST', F",
            "'abcTETESTabc', F",
    })
    void shouldRecognizeWord(String input, TestFinder.State expected) {
        assertEquals(expected, automaton.find(input));
    }
}
