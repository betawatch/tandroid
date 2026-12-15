// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class wy6 {
    public static final wy6 i = new wy6(new vy6());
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

    public wy6(vy6 vy6Var) {
        this.a = gmc.i0(vy6Var.a);
        this.c = gmc.i0(vy6Var.b);
        this.b = vy6Var.a;
        this.d = vy6Var.b;
        this.e = vy6Var.c;
        this.f = vy6Var.d;
        this.g = vy6Var.e;
        this.h = vy6Var.f;
    }

    public final vy6 a() {
        vy6 vy6Var = new vy6();
        vy6Var.a = this.b;
        vy6Var.b = this.d;
        vy6Var.c = this.e;
        vy6Var.d = this.f;
        vy6Var.e = this.g;
        vy6Var.f = this.h;
        return vy6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy6)) {
            return false;
        }
        wy6 wy6Var = (wy6) obj;
        return this.b == wy6Var.b && this.d == wy6Var.d && this.e == wy6Var.e && this.f == wy6Var.f && this.g == wy6Var.g && this.h == wy6Var.h;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
