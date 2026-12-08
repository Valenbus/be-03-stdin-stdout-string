package ar.edu.utn.frc.tup.piii;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.InputMismatchException;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;

    private ByteArrayInputStream testIn;
    private ByteArrayOutputStream testOut;

    @BeforeEach
    public void setUpOutput() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    public void restoreSystemInputOutput() {
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    @Test
    public void testCase1() {
        final String testString = "UTN" + System.lineSeparator() +
                "UTN" + System.lineSeparator();
        final String testOutput = "UTN" + System.lineSeparator() +
                "UTN" + System.lineSeparator() +
                "false" + System.lineSeparator() +
                "true" + System.lineSeparator();
        provideInput(testString);
        App.main(new String[0]);
        assertEquals(testOutput, getOutput());
    }

    @Test
    public void testCase2() {
        final String testString = "UTN" + System.lineSeparator() +
                "Utn" + System.lineSeparator();
        final String testOutput = "UTN" + System.lineSeparator() +
                "Utn" + System.lineSeparator() +
                "false" + System.lineSeparator() +
                "false" + System.lineSeparator();
        provideInput(testString);
        App.main(new String[0]);
        assertEquals(testOutput, getOutput());
    }

    @Test
    public void testCase3() {
        final String testString = "UTN FRC" + System.lineSeparator() +
                "UTN FRC" + System.lineSeparator();
        final String testOutput = "UTN FRC" + System.lineSeparator() +
                "UTN FRC" + System.lineSeparator() +
                "false" + System.lineSeparator() +
                "true" + System.lineSeparator();
        provideInput(testString);
        App.main(new String[0]);
        assertEquals(testOutput, getOutput());
    }

    @Test
    public void testCase4() {
        final String testString = "1" + System.lineSeparator() +
                "1" + System.lineSeparator();
        final String testOutput = "1" + System.lineSeparator() +
                "1" + System.lineSeparator() +
                "false" + System.lineSeparator() +
                "true" + System.lineSeparator();
        provideInput(testString);
        App.main(new String[0]);
        assertEquals(testOutput, getOutput());
    }


    private void provideInput(String data) {
        testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    private String getOutput() {
        return testOut.toString();
    }
}
