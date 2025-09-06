package org.example;

import org.junit.jupiter.api.*;

public class AnnotationDemo {
    @BeforeAll
    public static void BeforeAll()
    {
        System.out.println("Good afternoon");
    }
    @AfterAll
    public static void AfterAll()
    {
        System.out.println("Bye bye");
    }

    @BeforeEach
    public void BeforeEachTestCase()
    {
        System.out.println("I'm before Test case executed");
    }

    @AfterEach
    public void AfterEachTestCase()
    {
        System.out.println("I'm after Test case executed");
    }

    @Test
    public void FirstTestCase()
    {
        System.out.println("I'm a firest testcase.");
    }

    @Test
    public void SecondTestCase()
    {
        System.out.println("I'm a second testcase.");
    }

    @Nested
    @DisplayName("This is special test class")
    class SpecialTest
    {
        @Test
        public void special1()
        {
            System.out.println("I'm special test case #1");
        }
    }
}
