# Complex Bit Key Generator (v1.4)

A deterministic, collision-free bit key generator built on complex numbers ($i = \sqrt{-1}$) and the binomial expansion ladder of $(1 + i)^n$.

Instead of representing bits solely by scalar magnitude ($2^n$), this system maps every bit position onto a 2D complex plane—combining binary scaling with $45^\circ$ and $90^\circ$ phase rotations.

---

## 1. Mathematical Foundation

Using $i^2 = -1$, raising $(1 + i)$ to the $n$-th power produces a complex number $a + bi$ whose squared norm $|z|^2 = a^2 + b^2$ equals $2^n$, while rotating $+45^\circ$ ($\pi/4$ radians) at each step:

| Power ($n$) | Expansion $(1 + i)^n$ | Complex Value ($a + bi$) | Norm Squared ($|z|^2 = 2^n$) | Phase Angle |
| :--- | :--- | :--- | :--- | :--- |
| **0** | $(1+i)^0$ | $1 + 0i$ | **1** ($2^0$) | $0^\circ$ |
| **1** | $(1+i)^1$ | $1 + 1i$ | **2** ($2^1$) | $45^\circ$ |
| **2** | $(1+i)^2$ | $0 + 2i$ | **4** ($2^2$) | $90^\circ$ |
| **3** | $(1+i)^3$ | $-2 + 2i$ | **8** ($2^3$) | $135^\circ$ |
| **4** | $(1+i)^4$ | $-4 + 0i$ | **16** ($2^4$) | $180^\circ$ |
| **5** | $(1+i)^5$ | $-4 - 4i$ | **32** ($2^5$) | $225^\circ$ |
| **6** | $(1+i)^6$ | $0 - 8i$ | **64** ($2^6$) | $270^\circ$ |
| **7** | $(1+i)^7$ | $8 - 8i$ | **128** ($2^7$) | $315^\circ$ |
| **8** | $(1+i)^8$ | $16 + 0i$ | **256** ($2^8$) | $360^\circ$ ($0^\circ$) |
| **9** | $(1+i)^9$ | $16 + 16i$ | **512** ($2^9$) | $45^\circ$ |
| **10** | $(1+i)^{10}$ | $0 + 32i$ | **1024** ($2^{10}$) | $90^\circ$ |

---

## 2. Architecture & Locked Rules (v1.4)

1. **Bit Mapping (Imaginary Swap):**
   * **Bit = `1`:** Uses the base vector $(1 + i)^n = a + bi$.
   * **Bit = `0`:** Applies a $+90^\circ$ rotation via multiplication by $i$: $i(1 + i)^n = -b + ai$. *(Eliminates zero-energy dead zones so both `1` and `0` bits actively shape the key.)*
2. **Combination Math:**
   * All 11 complex vectors are summed into a single Master Complex Key:
     $$K = \sum_{n=0}^{10} T_n = A + Bi$$
3. **Key Size:**
   * **11 bits** ($n = 0 \dots 10$), spanning norms from $2^0 = 1$ up to $2^{10} = 1024$.
4. **Output Format:**
   * **Signed Hexadecimal Pair (`AA:BB`):** Real ($A$) and Imaginary ($B$) sums are formatted as 8-bit two's complement uppercase hex values separated by a colon.

---

## 3. Example Walkthrough

For the 11-bit input **`10100000101`** ($b_0$ to $b_{10}$):

* **`1` bits ($n = 0, 2, 8, 10$):** Sum to $17 + 34i$
* **`0` bits ($n = 1, 3, 4, 5, 6, 7, 9$):** Sum to $1 + 15i$
* **Total Complex Key ($K$):** $18 + 49i$
* **Final Hex Key (`AA:BB`):** **`12:31`**

---

## 4. Collision Audit & Security Properties

Exhaustive testing confirms that the v1.4 mapping is strictly **bijective (1-to-1)** with **zero collisions**:

* **10-bit subset ($n = 0 \dots 9$, $1,024$ combinations):** $1,024$ unique keys (**0 collisions**)
* **Full 11-bit table ($n = 0 \dots 10$, $2,048$ combinations):** $2,048$ unique keys (**0 collisions**)

Because $(1 + i)$ and $(1 - i)$ are Gaussian primes of norm $2$, their powers form an orthogonal complex radix base—ensuring no combination of lower-order bits can ever cancel out or mimic a higher-order bit.

---

## 5. Quick Start (Java)

### Prerequisites
* Java Development Kit (JDK 8 or higher)
* Zero external dependencies required

### Compile & Run
```bash
javac ComplexBitKeyGenerator.java
java ComplexBitKeyGenerator
```

### Usage in Code
```java
String key = ComplexBitKeyGenerator.generateKey("10100000101");
System.out.println(key); // Output: 12:31
```
