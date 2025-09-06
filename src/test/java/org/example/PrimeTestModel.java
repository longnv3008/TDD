package org.example;

public class PrimeTestModel {
    int number;
    boolean result;

    public boolean getResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public  PrimeTestModel(int number, boolean result) {
        this.number = number;
        this.result = result;
    }

    public void sayHello() throws IllegalAccessException {
        throw new IllegalAccessException("This method can't access");
    }
}
