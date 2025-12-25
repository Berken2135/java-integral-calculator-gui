# Integral Calculator (GUI) – Java Swing

A simple Java Swing application that approximates a definite integral using the **trapezoidal rule**.

Users enter:
- Lower bound `a`
- Upper bound `b`
- Number of steps `n`

Then the app computes an approximation of the integral and displays the result.

---

## Method

This project uses the **Trapezoidal Rule**:

- Step size: `h = (b - a) / n`
- Approximation:
    - `sum = 0.5 * (f(a) + f(b)) + Σ f(a + i*h)` for `i = 1..n-1`
    - `integral = sum * h`

Current function:
- `f(x) = x`

---

## How to Run

### Compile
```bash
javac IntegralCalculator.java
```