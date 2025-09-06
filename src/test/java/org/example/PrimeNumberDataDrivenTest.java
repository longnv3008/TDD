package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PrimeNumberDataDrivenTest {
    static boolean isFeatureEnabled() {
        // Implement your custom logic here
        return true; // or false based on your variable/condition
    }

    @ParameterizedTest(name= "Check number #{index}")
    //@CsvSource(value = {"2:False","3:True","4:False","5:True","6:False","7:False"}, delimiter = ':')
    //@CsvFileSource(resources = "/Data.csv", numLinesToSkip = 1)
    @MethodSource("randomData")
    //@EnabledOnOs({OS.WINDOWS, OS.LINUX})
    //@EnabledOnJre({JRE.JAVA_12})
    //@EnabledForJreRange(max = JRE.JAVA_12)
    @EnabledIf("isFeatureEnabled")

    public void check_number_is_prime_or_not(PrimeTestModel data){
        //Arrange
        PrimeNumber primeNumber = new PrimeNumber();

        //Action
        boolean actual = primeNumber.check(data.number);

        //Assertion
        assertEquals(data.result,actual);
    }

    static List<PrimeTestModel> randomData(){
        List<PrimeTestModel> list = new ArrayList<>();
        list.add(new PrimeTestModel(1,false));
        list.add(new PrimeTestModel(2,false));
        list.add(new PrimeTestModel(3,true));
        list.add(new PrimeTestModel(4,false));
        list.add(new PrimeTestModel(5,true));

        return list;
    }
}
