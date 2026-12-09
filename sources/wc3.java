// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wc3 {
    public final x41 a;
    public final ak9 b;
    public final fi0 c;
    public final s83 d;
    public final long e;
    public final long f;

    public wc3(long j, ak9 ak9Var, fi0 fi0Var, x41 x41Var, long j2, s83 s83Var) {
        this.e = j;
        this.b = ak9Var;
        this.c = fi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = s83Var;
    }

    public final wc3 a(long j, ak9 ak9Var) {
        long I;
        s83 b = this.b.b();
        s83 b2 = ak9Var.b();
        if (b == null || b2 == null || !b.R() || b.X(j) == 0 || b2.X(j) == 0) {
            return new wc3(j, ak9Var, this.c, this.a, this.f, b2);
        }
        long X = b.X(j);
        long U = b.U();
        long e = b.e(U);
        long j2 = X + U;
        long j3 = j2 - 1;
        long j4 = b.j(j3, j) + b.e(j3);
        long U2 = b2.U();
        long e2 = b2.e(U2);
        long j5 = this.f;
        if (j4 == e2) {
            I = (j2 - U2) + j5;
        } else {
            if (j4 < e2) {
                throw new si0();
            }
            I = e2 < e ? j5 - (b2.I(e, j) - U) : (b.I(e2, j) - U2) + j5;
        }
        return new wc3(j, ak9Var, this.c, this.a, I, b2);
    }

    public final long b(long j) {
        s83 s83Var = this.d;
        s83Var.getClass();
        long j2 = this.e;
        long r = s83Var.r(j2, j) + this.f;
        s83Var.getClass();
        return (s83Var.Z(j2, j) + r) - 1;
    }

    public final long c() {
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.X(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.R() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
