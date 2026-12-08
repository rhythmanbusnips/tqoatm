// free signals: https://194-242-56-10.sslip.io/m/gh
package com.quantfinlib.backtest.validation;

import com.quantfinlib.backtest.TradingStrategy;

import java.util.Map;

/** Builds a strategy instance from one parameter combination. */
@FunctionalInterface
public interface StrategyFactory {

    TradingStrategy create(Map<String, Double> params);
}
