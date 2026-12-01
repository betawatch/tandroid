// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vw2 extends ah0 {
    public final int F;
    public final long G;
    public final a41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public vw2(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, a41 a41Var) {
        super(n83Var, t83Var, kq4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = a41Var;
    }

    @Override // ud6
    public final void a() {
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (rx9 rx9Var : (rx9[]) ni2Var.c) {
                if (rx9Var.I != j) {
                    rx9Var.I = j;
                    rx9Var.C = true;
                }
            }
            a41 a41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            a41Var.b(ni2Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            t83 b = this.b.b(this.I);
            a7b a7bVar = this.r;
            ic3 ic3Var = new ic3(a7bVar, b.e, a7bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(ic3Var, a41.s);
                    x1f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = ic3Var.d - this.b.e;
                }
            }
            kq4 kq4Var = this.d;
            String str = kq4Var.s;
            int i = kq4Var.V;
            int i2 = kq4Var.W;
            if (pj7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                a7c R = ni2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new m28());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            cne.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            cne.a(this.r);
            throw th;
        }
    }

    @Override // lp6
    public final long b() {
        return this.s + this.F;
    }

    @Override // lp6
    public final boolean c() {
        return this.K;
    }

    @Override // ud6
    public final void e() {
        this.J = true;
    }
}
