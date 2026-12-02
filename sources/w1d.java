// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class w1d implements v1d {
    public final m94 a;
    public final c7c b;
    public final ct9 c;
    public final jq4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public w1d(m94 m94Var, c7c c7cVar, ct9 ct9Var, String str, int i) {
        this.a = m94Var;
        this.b = c7cVar;
        this.c = ct9Var;
        int i2 = ct9Var.a;
        int i3 = ct9Var.b;
        int i4 = (ct9Var.d * i2) / 8;
        int i5 = ct9Var.c;
        if (i5 != i4) {
            throw q28.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        iq4 iq4Var = new iq4();
        iq4Var.r = pj7.n("audio/wav");
        iq4Var.s = pj7.n(str);
        iq4Var.i = i7;
        iq4Var.j = i7;
        iq4Var.t = max;
        iq4Var.M = i2;
        int i8 = ct9Var.e;
        iq4Var.N = i8 == 0 ? -1 : i8 << 2;
        iq4Var.O = i3;
        iq4Var.P = i;
        this.d = new jq4(iq4Var);
    }

    @Override // v1d
    public final boolean a(ic3 ic3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(ic3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        ct9 ct9Var = this.c;
        int i3 = ct9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = ct9Var.b;
            String str = mhc.a;
            long b0 = j3 + mhc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // v1d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // v1d
    public final void c(int i, long j) {
        z1d z1dVar = new z1d(this.c, 1, i, j);
        this.a.f0(z1dVar);
        jq4 jq4Var = this.d;
        c7c c7cVar = this.b;
        c7cVar.g(jq4Var);
        c7cVar.d(z1dVar.e);
    }
}
