// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vx2 extends zh0 {
    public final int F;
    public final long G;
    public final x41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public vx2(o93 o93Var, u93 u93Var, sr4 sr4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, x41 x41Var) {
        super(o93Var, u93Var, sr4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = x41Var;
    }

    @Override // ig6
    public final void a() {
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (m0a m0aVar : (m0a[]) jj2Var.c) {
                if (m0aVar.I != j) {
                    m0aVar.I = j;
                    m0aVar.C = true;
                }
            }
            x41 x41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            x41Var.b(jj2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            u93 b = this.b.b(this.I);
            hab habVar = this.r;
            kd3 kd3Var = new kd3(habVar, b.e, habVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(kd3Var, x41.s);
                    g5f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = kd3Var.d - this.b.e;
                }
            }
            sr4 sr4Var = this.d;
            String str = sr4Var.s;
            int i = sr4Var.V;
            int i2 = sr4Var.W;
            if (tl7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                dac Q = jj2Var.Q(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    Q.e(0, new o58());
                    Q.a(i4 * j5, 0, 0, 0, null);
                }
            }
            hqe.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            hqe.a(this.r);
            throw th;
        }
    }

    @Override // as6
    public final long b() {
        return this.s + this.F;
    }

    @Override // ig6
    public final void c() {
        this.J = true;
    }

    @Override // as6
    public final boolean d() {
        return this.K;
    }
}
