package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PasswordHelperTest {
    @Test
    @DisplayName("Return false response with password less than 8 character")
    @Tag("sprint1")
    @Tag("integration")
    public void should_return_false_with_password_too_short()
    {
        String password = "123abc";
        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint1")
    public void should_return_false_without_uppercase()
    {
        String password = "1234abcd$";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint1")
    public void should_return_false_without_lowercase()
    {
        String password = "1234ABCD$";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint2")
    public void should_return_false_without_number()
    {
        String password = "abcdABCD$";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint2")
    public void should_return_false_without_special_character()
    {
        String password = "abcdABCD123";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint2")
    public void should_return_true_with_more_than_8_characters_and_other_matched()
    {
        String password = "abcABC123$";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(true, actualResult);
    }

    @Test
    @Tag("sprint2")
    public void should_return_false_if_password_is_null()
    {
        String password = null;

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }

    @Test
    @Tag("sprint2")
    public void should_return_false_if_password_inlude_space()
    {
        String password = "abc ABCD1234%";

        PasswordHelper pwdHelper = new PasswordHelper();
        boolean actualResult = pwdHelper.validate(password);

        assertEquals(false, actualResult);
    }
}
