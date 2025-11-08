import org.junit.Assert;
import org.junit.Test;
import org.example.Calculator;

public class CalculatorTest {

    @Test

    public void Add() {
        Calculator calculator = new Calculator();
        int result = calculator.add(3, 5);

        Assert.assertEquals(8, result);
    }
}
