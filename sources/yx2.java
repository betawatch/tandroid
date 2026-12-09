// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yx2 extends yh0 {
    public final int F;
    public final long G;
    public final x41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public yx2(q93 q93Var, w93 w93Var, ur4 ur4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, x41 x41Var) {
        super(q93Var, w93Var, ur4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = x41Var;
    }

    @Override // jg6
    public final void a() {
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (v0a v0aVar : (v0a[]) jj2Var.c) {
                if (v0aVar.I != j) {
                    v0aVar.I = j;
                    v0aVar.C = true;
                }
            }
            x41 x41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            x41Var.b(jj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            w93 b = this.b.b(this.I);
            mab mabVar = this.r;
            md3 md3Var = new md3(mabVar, b.e, mabVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(md3Var, x41.s);
                    p5f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = md3Var.d - this.b.e;
                }
            }
            ur4 ur4Var = this.d;
            String str = ur4Var.s;
            int i = ur4Var.V;
            int i2 = ur4Var.W;
            if (gm7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                jac L = jj2Var.L(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    L.e(0, new z58());
                    L.a(i4 * j5, 0, 0, 0, null);
                }
            }
            pqe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            pqe.a(this.r);
            throw th;
        }
    }

    @Override // bs6
    public final long b() {
        return this.s + this.F;
    }

    @Override // jg6
    public final void c() {
        this.J = true;
    }

    @Override // bs6
    public final boolean d() {
        return this.K;
    }
}
