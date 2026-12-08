// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.quantfinlib.backtest;

/**
 * Strategy performance analytics. Returns/drawdown are fractions; ratios are
 * annualized.
 */
public record PerformanceMetrics(
        double totalReturn,
        double cagr,
        double annualizedReturn,
        double annualizedVolatility,
        double sharpeRatio,
        double sortinoRatio,
        double calmarRatio,
        double maxDrawdown,
        double profitFactor,
        double winRate,
        int tradeCount,
        double finalEquity) {
}
