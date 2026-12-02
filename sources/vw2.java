// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vw2 extends ah0 {
    public final int F;
    public final long G;
    public final a41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public vw2(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, a41 a41Var) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = a41Var;
    }

    @Override // td6
    public final void a() {
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (sx9 sx9Var : (sx9[]) ni2Var.c) {
                if (sx9Var.I != j) {
                    sx9Var.I = j;
                    sx9Var.C = true;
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
            b7b b7bVar = this.r;
            ic3 ic3Var = new ic3(b7bVar, b.e, b7bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(ic3Var, a41.s);
                    y1f.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = ic3Var.d - this.b.e;
                }
            }
            jq4 jq4Var = this.d;
            String str = jq4Var.s;
            int i = jq4Var.V;
            int i2 = jq4Var.W;
            if (pj7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                c7c R = ni2Var.R(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    R.e(0, new n28());
                    R.a(i4 * j5, 0, 0, 0, null);
                }
            }
            dne.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            dne.a(this.r);
            throw th;
        }
    }

    @Override // kp6
    public final long b() {
        return this.s + this.F;
    }

    @Override // kp6
    public final boolean c() {
        return this.K;
    }

    @Override // td6
    public final void e() {
        this.J = true;
    }
}
