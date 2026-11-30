// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class za3 {
    public final p31 a;
    public final lf9 b;
    public final xg0 c;
    public final v63 d;
    public final long e;
    public final long f;

    public za3(long j, lf9 lf9Var, xg0 xg0Var, p31 p31Var, long j2, v63 v63Var) {
        this.e = j;
        this.b = lf9Var;
        this.c = xg0Var;
        this.f = j2;
        this.a = p31Var;
        this.d = v63Var;
    }

    public final za3 a(long j, lf9 lf9Var) {
        long G;
        v63 b = this.b.b();
        v63 b2 = lf9Var.b();
        if (b == null || b2 == null || !b.N() || b.W(j) == 0 || b2.W(j) == 0) {
            return new za3(j, lf9Var, this.c, this.a, this.f, b2);
        }
        long W = b.W(j);
        long T = b.T();
        long f = b.f(T);
        long j2 = W + T;
        long j3 = j2 - 1;
        long k = b.k(j3, j) + b.f(j3);
        long T2 = b2.T();
        long f2 = b2.f(T2);
        long j4 = this.f;
        if (k == f2) {
            G = (j2 - T2) + j4;
        } else {
            if (k < f2) {
                throw new kh0();
            }
            G = f2 < f ? j4 - (b2.G(f, j) - T) : (b.G(f2, j) - T2) + j4;
        }
        return new za3(j, lf9Var, this.c, this.a, G, b2);
    }

    public final long b(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        long j2 = this.e;
        long p = v63Var.p(j2, j) + this.f;
        v63Var.getClass();
        return (v63Var.Z(j2, j) + p) - 1;
    }

    public final long c() {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.N() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
