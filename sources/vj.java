// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vj {
    public final wj a;
    public final long b;

    public vj(long j, wj wjVar) {
        this.a = wjVar;
        this.b = j;
    }

    public static vj h(long j, wj wjVar) {
        if (wjVar == null) {
            return null;
        }
        return new vj(j * 1000000000, wjVar);
    }

    public static vj i(String str, wj wjVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), wjVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static vj j(long j, wj wjVar) {
        if (wjVar == null) {
            return null;
        }
        return new vj(j, wjVar);
    }

    public static vj k(double d, wj wjVar) {
        wj wjVar2 = wj.b;
        if (wjVar == wjVar2) {
            return new vj((long) ((d / yg7.s1(xgc.t0).l4.k.i) * 1.0E9d), wjVar2).o(2);
        }
        wj wjVar3 = wj.a;
        return wjVar == wjVar3 ? new vj((long) (((d * 100000.0d) / yg7.s1(xgc.t0).l4.B3.i) * 1.0E9d), wjVar3).o(0) : h(0L, wjVar);
    }

    public static vj m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, wj.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, wj.b);
        }
        return null;
    }

    public static vj n(TL_stars.StarsAmount starsAmount) {
        vj m = m(starsAmount);
        return m != null ? m : j(0L, wj.a);
    }

    public final long a() {
        return this.b / 1000000000;
    }

    public final String b() {
        BigDecimal divide = new BigDecimal(this.b).divide(BigDecimal.valueOf(1000000000L), MathContext.UNLIMITED);
        return (divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros()).toPlainString();
    }

    public final double c() {
        return this.b / 1.0E9d;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder(of6.E(a(), ','));
        long j = this.b % 1000000000;
        if (j == 0) {
            return sb.toString();
        }
        sb.append('.');
        String l = Long.toString(j);
        int length = 9 - l.length();
        for (int i = 0; i < length; i++) {
            sb.append('0');
        }
        int length2 = l.length();
        while (length2 > 0 && l.charAt(length2 - 1) == '0') {
            length2--;
        }
        sb.append((CharSequence) l, 0, length2);
        return sb.toString();
    }

    public final vj e(wj wjVar) {
        return this.a == wjVar ? this : k(f(), wjVar);
    }

    public final boolean equals(Object obj) {
        vj vjVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof vj) && (this == (vjVar = (vj) obj) || (this.a == vjVar.a && this.b == vjVar.b));
    }

    public final double f() {
        wj wjVar = this.a;
        if (wjVar == wj.a) {
            return ((c() / 1000.0d) * yg7.s1(xgc.t0).l4.B3.i) / 100.0d;
        }
        if (wjVar == wj.b) {
            return c() * yg7.s1(xgc.t0).l4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        wj wjVar = this.a;
        if (j == 0) {
            int ordinal = wjVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? of6.H(' ', "TonCount", (int) a()) : "" : of6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = wjVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : of6.a0(null, null, 2131743689, b()) : of6.a0(null, null, 2131744756, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final vj o(int i) {
        long j = 9 - i;
        if (j <= 0) {
            return this;
        }
        long j2 = 1;
        for (int i2 = 0; i2 < j; i2++) {
            j2 *= 10;
        }
        return j((this.b / j2) * j2, this.a);
    }

    public final vj p() {
        vj o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final TL_stars.StarsAmount q() {
        wj wjVar = wj.a;
        long j = this.b;
        wj wjVar2 = this.a;
        if (wjVar2 == wjVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (wjVar2 != wj.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
