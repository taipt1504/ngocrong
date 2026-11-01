package dev.taipt.manager.ui.fleet;

/**
 * A status family, painted with its own shape as well as its color (never color alone, 3.5): running ●, working ◌,
 * waiting ◷, problem !, failed ✕, idle ○.
 */
public enum Kind { OK, BUSY, WAIT, WARN, ERROR, IDLE }
