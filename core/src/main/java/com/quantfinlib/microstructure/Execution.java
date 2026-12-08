// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.quantfinlib.microstructure;

import com.quantfinlib.core.Side;

/** A matched trade (fill) for TCA and venue analytics. */
public record Execution(String symbol, Side side, double price, long quantity,
                        long timestampNanos, String venue) {

    public double notional() {
        return price * quantity;
    }
}
