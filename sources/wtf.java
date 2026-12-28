// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wtf implements vtf {
    public final yb4 a;
    public final axe b;
    public final vn2 c;
    public final dt4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public wtf(yb4 yb4Var, axe axeVar, vn2 vn2Var, String str, int i) {
        this.a = yb4Var;
        this.b = axeVar;
        this.c = vn2Var;
        int i2 = vn2Var.a;
        int i3 = vn2Var.b;
        int i4 = (vn2Var.d * i2) / 8;
        int i5 = vn2Var.c;
        if (i5 != i4) {
            throw c78.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        ct4 ct4Var = new ct4();
        ct4Var.r = sm7.n("audio/wav");
        ct4Var.s = sm7.n(str);
        ct4Var.i = i7;
        ct4Var.j = i7;
        ct4Var.t = max;
        ct4Var.M = i2;
        int i8 = vn2Var.f;
        ct4Var.N = i8 == 0 ? -1 : i8 << 2;
        ct4Var.O = i3;
        ct4Var.P = i;
        this.d = new dt4(ct4Var);
    }

    @Override // vtf
    public final boolean a(sd3 sd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(sd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        vn2 vn2Var = this.c;
        int i3 = vn2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = vn2Var.b;
            String str = t7f.a;
            long g0 = j3 + t7f.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // vtf
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // vtf
    public final void c(int i, long j) {
        ztf ztfVar = new ztf(this.c, 1, i, j);
        this.a.Z0(ztfVar);
        dt4 dt4Var = this.d;
        axe axeVar = this.b;
        axeVar.g(dt4Var);
        axeVar.d(ztfVar.e);
    }
}
