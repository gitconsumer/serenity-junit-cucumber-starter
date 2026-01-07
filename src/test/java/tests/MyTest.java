package tests;

import jxl.common.Assert;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SerenityJUnit5Extension.class)
public class MyTest {
    @Test
    @DisplayName("This test runs through")
    void somethingNeedsToBeTrue() {
        Assert.verify(true);
    }
}
