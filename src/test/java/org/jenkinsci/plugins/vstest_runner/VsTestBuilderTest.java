package org.jenkinsci.plugins.vstest_runner;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.nullValue;

public class VsTestBuilderTest {

    @Test
    public void detectsBlankValues() {
        assertThat(VsTestBuilder.isBlank(null), is(true));
        assertThat(VsTestBuilder.isBlank(""), is(true));
        assertThat(VsTestBuilder.isBlank(" \t\r\n"), is(true));
        assertThat(VsTestBuilder.isBlank(" value "), is(false));
    }

    @Test
    public void capitalizesFirstCharacter() {
        assertThat(VsTestBuilder.capitalize(null), nullValue());
        assertThat(VsTestBuilder.capitalize(""), is(""));
        assertThat(VsTestBuilder.capitalize("framework45"), is("Framework45"));
        assertThat(VsTestBuilder.capitalize("Framework45"), is("Framework45"));
    }
}
