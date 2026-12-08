// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.quantfinlib.marketdata;

/** Callback for market data events. Invoked on the processor's consumer thread. */
@FunctionalInterface
public interface MarketDataListener {

    void onEvent(MarketDataEvent event);
}
