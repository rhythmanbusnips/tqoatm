// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
/**
 * Portfolio optimisers and the solvers behind them. The main classes:
 * {@link com.quantfinlib.optimization.PortfolioOptimizer} (max Sharpe, min
 * volatility, efficient frontier — derivative-free and deterministic),
 * {@link com.quantfinlib.optimization.RiskParityOptimizer} (equal risk
 * contribution), {@link com.quantfinlib.optimization.BlackLitterman}
 * (equilibrium returns blended with confidence-weighted views) and
 * {@link com.quantfinlib.optimization.ConstrainedPortfolioOptimizer}
 * (position caps/floors and turnover penalties against current holdings).
 */
@NullMarked
package com.quantfinlib.optimization;

import org.jspecify.annotations.NullMarked;
