// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class xv6 {
    public static final xv6 i = new xv6(new wv6());
    public static final String j = "0";
    public static final String k = "1";
    public static final String l = "2";
    public static final String m = "3";
    public static final String n = "4";
    public static final String o = "5";
    public static final String p = "6";
    public static final String q = "7";
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public xv6(wv6 wv6Var) {
        this.a = mhc.i0(wv6Var.a);
        this.c = mhc.i0(wv6Var.b);
        this.b = wv6Var.a;
        this.d = wv6Var.b;
        this.e = wv6Var.c;
        this.f = wv6Var.d;
        this.g = wv6Var.e;
        this.h = wv6Var.f;
    }

    public final wv6 a() {
        wv6 wv6Var = new wv6();
        wv6Var.a = this.b;
        wv6Var.b = this.d;
        wv6Var.c = this.e;
        wv6Var.d = this.f;
        wv6Var.e = this.g;
        wv6Var.f = this.h;
        return wv6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv6)) {
            return false;
        }
        xv6 xv6Var = (xv6) obj;
        return this.b == xv6Var.b && this.d == xv6Var.d && this.e == xv6Var.e && this.f == xv6Var.f && this.g == xv6Var.g && this.h == xv6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
