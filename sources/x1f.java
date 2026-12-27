// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x1f implements w1f {
    public final nf4 a;
    public final m4e b;
    public final jq2 c;
    public final bx4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public x1f(nf4 nf4Var, m4e m4eVar, jq2 jq2Var, String str, int i) {
        this.a = nf4Var;
        this.b = m4eVar;
        this.c = jq2Var;
        int i2 = jq2Var.a;
        int i3 = jq2Var.b;
        int i4 = (jq2Var.d * i2) / 8;
        int i5 = jq2Var.c;
        if (i5 != i4) {
            throw wd8.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        ax4 ax4Var = new ax4();
        ax4Var.r = ht7.n("audio/wav");
        ax4Var.s = ht7.n(str);
        ax4Var.i = i7;
        ax4Var.j = i7;
        ax4Var.t = max;
        ax4Var.M = i2;
        int i8 = jq2Var.f;
        ax4Var.N = i8 == 0 ? -1 : i8 << 2;
        ax4Var.O = i3;
        ax4Var.P = i;
        this.d = new bx4(ax4Var);
    }

    @Override // w1f
    public final boolean a(og3 og3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(og3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        jq2 jq2Var = this.c;
        int i3 = jq2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = jq2Var.b;
            String str = ufe.a;
            long g0 = j3 + ufe.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // w1f
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // w1f
    public final void c(int i, long j) {
        a2f a2fVar = new a2f(this.c, 1, i, j);
        this.a.E0(a2fVar);
        bx4 bx4Var = this.d;
        m4e m4eVar = this.b;
        m4eVar.g(bx4Var);
        m4eVar.d(a2fVar.e);
    }
}
