// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wid implements vid {
    public final tf4 a;
    public final llc b;
    public final qq2 c;
    public final gx4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public wid(tf4 tf4Var, llc llcVar, qq2 qq2Var, String str, int i) {
        this.a = tf4Var;
        this.b = llcVar;
        this.c = qq2Var;
        int i2 = qq2Var.a;
        int i3 = qq2Var.b;
        int i4 = (qq2Var.d * i2) / 8;
        int i5 = qq2Var.c;
        if (i5 != i4) {
            throw be8.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        fx4 fx4Var = new fx4();
        fx4Var.r = lt7.n("audio/wav");
        fx4Var.s = lt7.n(str);
        fx4Var.i = i7;
        fx4Var.j = i7;
        fx4Var.t = max;
        fx4Var.M = i2;
        int i8 = qq2Var.f;
        fx4Var.N = i8 == 0 ? -1 : i8 << 2;
        fx4Var.O = i3;
        fx4Var.P = i;
        this.d = new gx4(fx4Var);
    }

    @Override // vid
    public final boolean a(vg3 vg3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(vg3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        qq2 qq2Var = this.c;
        int i3 = qq2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = qq2Var.b;
            String str = swc.a;
            long g0 = j3 + swc.g0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(g0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // vid
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // vid
    public final void c(int i, long j) {
        zid zidVar = new zid(this.c, 1, i, j);
        this.a.z1(zidVar);
        gx4 gx4Var = this.d;
        llc llcVar = this.b;
        llcVar.g(gx4Var);
        llcVar.d(zidVar.e);
    }
}
