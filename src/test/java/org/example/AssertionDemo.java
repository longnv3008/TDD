package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class AssertionDemo {
    @Test
    public void TestAssertion() {
        int number = 11;
        String name= "nguyễn thu hương";

        List<Integer> list = Arrays.asList(1,2,3,4,5);

        assertEquals(11, number); //Junit
        assertTrue(number>5);
        assertTrue(number>=5);
        assertTrue(name.startsWith("nguyễn"));
        assertTrue(name.endsWith("hương"));
        assertTrue(list.size()==5); //assertEquals(list.size(), 5);

        assertThat(number, equalTo(11)); //Hamcrest
        assertThat(number, greaterThan(5));
        assertThat(number, greaterThanOrEqualTo(5));
        assertThat(name, startsWith("nguyễn"));
        assertThat(name, endsWith("hương"));
        assertThat(list, hasSize(5));
        assertThat(list, hasItem(4)); //Kiểm tra có item số 5 trong list hay không?
        assertThat(list, hasItems(3,4));
        assertThat(list, contains(1,2,3,4,5)); //Kiểm tra trong list có chưa các số 1,2,3
        assertThat(list, containsInAnyOrder(5,2,3,4,1));
        assertThat(list, not(hasItem(10)));


        //Assert All
        PrimeTestModel datainTest = new PrimeTestModel(5,true);
        //Junit
        assertAll(
                ()->assertEquals(5, datainTest.getNumber()),
                ()->assertTrue(datainTest.getResult())
        );

        //Hamcrest
        assertAll(
                ()->assertThat(datainTest.getNumber(), equalTo(5)),
                ()->assertThat(datainTest.getResult(), equalTo(true))
        );

        String text="hello World";
        assertThat(text, allOf(startsWith("hello"), endsWith("World")));

        //Assert Exception
        Exception ex = assertThrows(IllegalAccessException.class, datainTest::sayHello);
        assertThat(ex.getMessage(), equalTo("This method can't access"));
    }
}
