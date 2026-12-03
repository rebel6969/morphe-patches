/*
 * Adapted from https://github.com/heval99/Heval-Morphe-Patches
 * at a15ce1783a49be96bc8747df307fc08bca12fb88 (GPL-3.0).
 * Truecaller integration by Rebel6969; original notices retained below.
 */
package app.template.extension.truecaller;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class NagPromosTest {
    @Test
    public void featureOnAlwaysHidesThePromo() {
        assertFalse(NagPromos.decide(true, true));
        assertFalse(NagPromos.decide(true, false));
    }

    @Test
    public void featureOffKeepsTheStockAnswer() {
        assertTrue(NagPromos.decide(false, true));
        assertFalse(NagPromos.decide(false, false));
    }
}
