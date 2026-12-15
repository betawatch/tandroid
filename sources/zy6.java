// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class zy6 {
    public static final zy6 i = new zy6(new yy6());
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

    public zy6(yy6 yy6Var) {
        this.a = nmc.i0(yy6Var.a);
        this.c = nmc.i0(yy6Var.b);
        this.b = yy6Var.a;
        this.d = yy6Var.b;
        this.e = yy6Var.c;
        this.f = yy6Var.d;
        this.g = yy6Var.e;
        this.h = yy6Var.f;
    }

    public final yy6 a() {
        yy6 yy6Var = new yy6();
        yy6Var.a = this.b;
        yy6Var.b = this.d;
        yy6Var.c = this.e;
        yy6Var.d = this.f;
        yy6Var.e = this.g;
        yy6Var.f = this.h;
        return yy6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy6)) {
            return false;
        }
        zy6 zy6Var = (zy6) obj;
        return this.b == zy6Var.b && this.d == zy6Var.d && this.e == zy6Var.e && this.f == zy6Var.f && this.g == zy6Var.g && this.h == zy6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
