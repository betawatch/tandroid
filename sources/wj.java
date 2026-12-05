// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wj {
    public final xj a;
    public final long b;

    public wj(long j, xj xjVar) {
        this.a = xjVar;
        this.b = j;
    }

    public static wj h(long j, xj xjVar) {
        if (xjVar == null) {
            return null;
        }
        return new wj(j * 1000000000, xjVar);
    }

    public static wj i(String str, xj xjVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), xjVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static wj j(long j, xj xjVar) {
        if (xjVar == null) {
            return null;
        }
        return new wj(j, xjVar);
    }

    public static wj k(double d, xj xjVar) {
        xj xjVar2 = xj.b;
        if (xjVar == xjVar2) {
            return new wj((long) ((d / kh7.s1(nic.t0).n4.k.i) * 1.0E9d), xjVar2).o(2);
        }
        xj xjVar3 = xj.a;
        return xjVar == xjVar3 ? new wj((long) (((d * 100000.0d) / kh7.s1(nic.t0).n4.C3.i) * 1.0E9d), xjVar3).o(0) : h(0L, xjVar);
    }

    public static wj m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, xj.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, xj.b);
        }
        return null;
    }

    public static wj n(TL_stars.StarsAmount starsAmount) {
        wj m = m(starsAmount);
        return m != null ? m : j(0L, xj.a);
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
        StringBuilder sb = new StringBuilder(ag6.E(a(), ','));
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

    public final wj e(xj xjVar) {
        return this.a == xjVar ? this : k(f(), xjVar);
    }

    public final boolean equals(Object obj) {
        wj wjVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof wj) && (this == (wjVar = (wj) obj) || (this.a == wjVar.a && this.b == wjVar.b));
    }

    public final double f() {
        xj xjVar = this.a;
        if (xjVar == xj.a) {
            return ((c() / 1000.0d) * kh7.s1(nic.t0).n4.C3.i) / 100.0d;
        }
        if (xjVar == xj.b) {
            return c() * kh7.s1(nic.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        xj xjVar = this.a;
        if (j == 0) {
            int ordinal = xjVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? ag6.H(' ', "TonCount", (int) a()) : "" : ag6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = xjVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : ag6.a0(null, null, 2131743644, b()) : ag6.a0(null, null, 2131744711, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final wj o(int i) {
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

    public final wj p() {
        wj o = o(2);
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
        xj xjVar = xj.a;
        long j = this.b;
        xj xjVar2 = this.a;
        if (xjVar2 == xjVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        }
        if (xjVar2 != xj.b) {
            return null;
        }
        TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
        tL_starsTonAmount.amount = j;
        return tL_starsTonAmount;
    }
}
