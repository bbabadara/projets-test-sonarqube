package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests pour les exemples de code vulnérable.
 */
public class VulnerableExamplesTest {

    @Test
    public void testSqlInjectionSafe() {
        VulnerableExamples examples = new VulnerableExamples();
        String result = examples.sqlInjectionSafe("test");
        assertNotNull(result);
        assertTrue(result.contains("?"));
    }

    @Test
    public void testXssSafe() {
        VulnerableExamples examples = new VulnerableExamples();
        String result = examples.xssSafe("<script>alert('xss')</script>");
        assertNotNull(result);
        assertFalse(result.contains("<script>"));
    }

    @Test
    public void testEscapeHtml() {
        VulnerableExamples examples = new VulnerableExamples();
        String result = examples.xssSafe("Hello <world>");
        assertEquals("Hello &lt;world&gt;", result);
    }
}
