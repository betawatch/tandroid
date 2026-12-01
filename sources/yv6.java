// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class yv6 {
    public static final yv6 i = new yv6(new xv6());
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

    public yv6(xv6 xv6Var) {
        this.a = jhc.i0(xv6Var.a);
        this.c = jhc.i0(xv6Var.b);
        this.b = xv6Var.a;
        this.d = xv6Var.b;
        this.e = xv6Var.c;
        this.f = xv6Var.d;
        this.g = xv6Var.e;
        this.h = xv6Var.f;
    }

    public final xv6 a() {
        xv6 xv6Var = new xv6();
        xv6Var.a = this.b;
        xv6Var.b = this.d;
        xv6Var.c = this.e;
        xv6Var.d = this.f;
        xv6Var.e = this.g;
        xv6Var.f = this.h;
        return xv6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yv6)) {
            return false;
        }
        yv6 yv6Var = (yv6) obj;
        return this.b == yv6Var.b && this.d == yv6Var.d && this.e == yv6Var.e && this.f == yv6Var.f && this.g == yv6Var.g && this.h == yv6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
