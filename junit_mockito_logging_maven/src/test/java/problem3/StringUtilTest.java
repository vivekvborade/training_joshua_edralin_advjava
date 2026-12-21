package problem3;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

// Write a parameterized test that checks 5 palindrome strings.
class StringUtilTest {

    @ParameterizedTest(name = "{0} is a palindrome")
    @ValueSource(strings = {"madam", "racecar", "level", "noon", "Refer"})
    void palindromes(String word) {
        assertTrue(StringUtil.isPalindrome(word));
    }

    @ParameterizedTest(name = "{0} is not a palindrome")
    @ValueSource(strings = {"dog", "cat", "moon"})
    void notPalindromes(String word) {
        assertFalse(StringUtil.isPalindrome(word));
    }
}