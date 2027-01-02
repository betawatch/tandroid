// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wk {
    public final xk a;
    public final long b;

    public wk(long j, xk xkVar) {
        this.a = xkVar;
        this.b = j;
    }

    public static wk h(long j, xk xkVar) {
        if (xkVar == null) {
            return null;
        }
        return new wk(j * 1000000000, xkVar);
    }

    public static wk i(String str, xk xkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), xkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static wk j(long j, xk xkVar) {
        if (xkVar == null) {
            return null;
        }
        return new wk(j, xkVar);
    }

    public static wk k(double d, xk xkVar) {
        xk xkVar2 = xk.b;
        if (xkVar == xkVar2) {
            return new wk((long) ((d / rd7.w1(yhf.w0).r4.k.i) * 1.0E9d), xkVar2).o(2);
        }
        xk xkVar3 = xk.a;
        return xkVar == xkVar3 ? new wk((long) (((d * 100000.0d) / rd7.w1(yhf.w0).r4.J3.i) * 1.0E9d), xkVar3).o(0) : h(0L, xkVar);
    }

    public static wk m(ayc aycVar) {
        if (aycVar instanceof byc) {
            return j((aycVar.amount * 1000000000) + aycVar.nanos, xk.a);
        }
        if (aycVar instanceof cyc) {
            return j(aycVar.amount, xk.b);
        }
        return null;
    }

    public static wk n(ayc aycVar) {
        wk m = m(aycVar);
        return m != null ? m : j(0L, xk.a);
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
        StringBuilder sb = new StringBuilder(md6.E(a(), ','));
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

    public final wk e(xk xkVar) {
        return this.a == xkVar ? this : k(f(), xkVar);
    }

    public final boolean equals(Object obj) {
        wk wkVar;
        if (this == obj) {
            return true;
        }
        return (obj instanceof wk) && (this == (wkVar = (wk) obj) || (this.a == wkVar.a && this.b == wkVar.b));
    }

    public final double f() {
        xk xkVar = this.a;
        if (xkVar == xk.a) {
            return ((c() / 1000.0d) * rd7.w1(yhf.w0).r4.J3.i) / 100.0d;
        }
        if (xkVar == xk.b) {
            return c() * rd7.w1(yhf.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        long j = this.b % 1000000000;
        xk xkVar = this.a;
        if (j == 0) {
            int ordinal = xkVar.ordinal();
            return ordinal != 0 ? ordinal == 1 ? md6.H(' ', "TonCount", (int) a()) : "" : md6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = xkVar.ordinal();
        return ordinal2 != 0 ? ordinal2 != 1 ? "" : md6.a0(null, null, 2131743399, b()) : md6.a0(null, null, 2131744530, b());
    }

    public final boolean l() {
        return this.b == 0;
    }

    public final wk o(int i) {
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

    public final wk p() {
        wk o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final ayc q() {
        xk xkVar = xk.a;
        long j = this.b;
        xk xkVar2 = this.a;
        if (xkVar2 == xkVar) {
            byc bycVar = new byc();
            bycVar.amount = j / 1000000000;
            bycVar.nanos = (int) (j % 1000000000);
            return bycVar;
        }
        if (xkVar2 != xk.b) {
            return null;
        }
        cyc cycVar = new cyc();
        cycVar.amount = j;
        return cycVar;
    }
}
