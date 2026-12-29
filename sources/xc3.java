// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xc3 {
    public final g51 a;
    public final tl9 b;
    public final wi0 c;
    public final k83 d;
    public final long e;
    public final long f;

    public xc3(long j, tl9 tl9Var, wi0 wi0Var, g51 g51Var, long j2, k83 k83Var) {
        this.e = j;
        this.b = tl9Var;
        this.c = wi0Var;
        this.f = j2;
        this.a = g51Var;
        this.d = k83Var;
    }

    public final xc3 a(long j, tl9 tl9Var) {
        long p0;
        k83 c = this.b.c();
        k83 c2 = tl9Var.c();
        if (c == null || c2 == null || !c.K0() || c.N0(j) == 0 || c2.N0(j) == 0) {
            return new xc3(j, tl9Var, this.c, this.a, this.f, c2);
        }
        long N0 = c.N0(j);
        long M0 = c.M0();
        long b = c.b(M0);
        long j2 = N0 + M0;
        long j3 = j2 - 1;
        long q = c.q(j3, j) + c.b(j3);
        long M02 = c2.M0();
        long b2 = c2.b(M02);
        long j4 = this.f;
        if (q == b2) {
            p0 = (j2 - M02) + j4;
        } else {
            if (q < b2) {
                throw new jj0();
            }
            p0 = b2 < b ? j4 - (c2.p0(b, j) - M0) : (c.p0(b2, j) - M02) + j4;
        }
        return new xc3(j, tl9Var, this.c, this.a, p0, c2);
    }

    public final long b(long j) {
        k83 k83Var = this.d;
        k83Var.getClass();
        long j2 = this.e;
        long x = k83Var.x(j2, j) + this.f;
        k83Var.getClass();
        return (k83Var.i1(j2, j) + x) - 1;
    }

    public final long c() {
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.N0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.q(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.b(j - this.f);
    }

    public final boolean f(long j, long j2) {
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.K0() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
