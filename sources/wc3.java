// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wc3 {
    public final f51 a;
    public final bk9 b;
    public final wi0 c;
    public final j83 d;
    public final long e;
    public final long f;

    public wc3(long j, bk9 bk9Var, wi0 wi0Var, f51 f51Var, long j2, j83 j83Var) {
        this.e = j;
        this.b = bk9Var;
        this.c = wi0Var;
        this.f = j2;
        this.a = f51Var;
        this.d = j83Var;
    }

    public final wc3 a(long j, bk9 bk9Var) {
        long p0;
        j83 c = this.b.c();
        j83 c2 = bk9Var.c();
        if (c == null || c2 == null || !c.F0() || c.M0(j) == 0 || c2.M0(j) == 0) {
            return new wc3(j, bk9Var, this.c, this.a, this.f, c2);
        }
        long M0 = c.M0(j);
        long L0 = c.L0();
        long b = c.b(L0);
        long j2 = M0 + L0;
        long j3 = j2 - 1;
        long q = c.q(j3, j) + c.b(j3);
        long L02 = c2.L0();
        long b2 = c2.b(L02);
        long j4 = this.f;
        if (q == b2) {
            p0 = (j2 - L02) + j4;
        } else {
            if (q < b2) {
                throw new jj0();
            }
            p0 = b2 < b ? j4 - (c2.p0(b, j) - L0) : (c.p0(b2, j) - L02) + j4;
        }
        return new wc3(j, bk9Var, this.c, this.a, p0, c2);
    }

    public final long b(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        long j2 = this.e;
        long x = j83Var.x(j2, j) + this.f;
        j83Var.getClass();
        return (j83Var.h1(j2, j) + x) - 1;
    }

    public final long c() {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.M0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.q(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.b(j - this.f);
    }

    public final boolean f(long j, long j2) {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.F0() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
