// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class yt6 {
    public static final yt6 i = new yt6(new xt6());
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

    public yt6(xt6 xt6Var) {
        this.a = xec.i0(xt6Var.a);
        this.c = xec.i0(xt6Var.b);
        this.b = xt6Var.a;
        this.d = xt6Var.b;
        this.e = xt6Var.c;
        this.f = xt6Var.d;
        this.g = xt6Var.e;
        this.h = xt6Var.f;
    }

    public final xt6 a() {
        xt6 xt6Var = new xt6();
        xt6Var.a = this.b;
        xt6Var.b = this.d;
        xt6Var.c = this.e;
        xt6Var.d = this.f;
        xt6Var.e = this.g;
        xt6Var.f = this.h;
        return xt6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt6)) {
            return false;
        }
        yt6 yt6Var = (yt6) obj;
        return this.b == yt6Var.b && this.d == yt6Var.d && this.e == yt6Var.e && this.f == yt6Var.f && this.g == yt6Var.g && this.h == yt6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
