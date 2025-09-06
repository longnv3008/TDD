package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class DataDrivenDemo {

    @ParameterizedTest(name = "Test Data Driven with value: {0}")
    @ValueSource(ints={1,2,3,4,5})
    public void TestDataDriven(int number) {
        System.out.println(number);
    }
}
