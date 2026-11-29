// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xw2 extends qh0 {
    public final int F;
    public final long G;
    public final o41 H;
    public long I;
    public volatile boolean J;
    public boolean K;

    public xw2(p83 p83Var, v83 v83Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, o41 o41Var) {
        super(p83Var, v83Var, np4Var, i, obj, j, j2, j3, j4, j5);
        this.F = i2;
        this.G = j6;
        this.H = o41Var;
    }

    @Override // nc6
    public final void a() {
        nz6 nz6Var = this.y;
        nz6Var.getClass();
        if (this.I == 0) {
            long j = this.G;
            for (rv9 rv9Var : (rv9[]) nz6Var.c) {
                if (rv9Var.I != j) {
                    rv9Var.I = j;
                    rv9Var.C = true;
                }
            }
            o41 o41Var = this.H;
            long j2 = this.w;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.G;
            long j4 = this.x;
            o41Var.b(nz6Var, j3, j4 != -9223372036854775807L ? j4 - this.G : -9223372036854775807L);
        }
        try {
            v83 b = this.b.b(this.I);
            v4b v4bVar = this.r;
            kc3 kc3Var = new kc3(v4bVar, b.e, v4bVar.open(b));
            while (!this.J) {
                try {
                    int b2 = this.H.a.b(kc3Var, o41.s);
                    kze.p(b2 != 1);
                    if (!(b2 == 0)) {
                        break;
                    }
                } finally {
                    this.I = kc3Var.d - this.b.e;
                }
            }
            np4 np4Var = this.d;
            String str = np4Var.s;
            int i = np4Var.V;
            int i2 = np4Var.W;
            if (hi7.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                y4c Q = nz6Var.Q(4);
                int i3 = i * i2;
                long j5 = (this.n - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    Q.e(0, new n08());
                    Q.a(i4 * j5, 0, 0, 0, null);
                }
            }
            wje.a(this.r);
            this.K = !this.J;
        } catch (Throwable th) {
            wje.a(this.r);
            throw th;
        }
    }

    @Override // do6
    public final long b() {
        return this.s + this.F;
    }

    @Override // nc6
    public final void c() {
        this.J = true;
    }

    @Override // do6
    public final boolean d() {
        return this.K;
    }
}
