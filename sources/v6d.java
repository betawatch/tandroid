// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class v6d implements u6d {
    public final bb4 a;
    public final wbc b;
    public final bx9 c;
    public final fs4 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public v6d(bb4 bb4Var, wbc wbcVar, bx9 bx9Var, String str, int i) {
        this.a = bb4Var;
        this.b = wbcVar;
        this.c = bx9Var;
        int i2 = bx9Var.a;
        int i3 = bx9Var.b;
        int i4 = (bx9Var.d * i2) / 8;
        int i5 = bx9Var.c;
        if (i5 != i4) {
            throw s68.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        es4 es4Var = new es4();
        es4Var.r = qm7.n("audio/wav");
        es4Var.s = qm7.n(str);
        es4Var.i = i7;
        es4Var.j = i7;
        es4Var.t = max;
        es4Var.M = i2;
        int i8 = bx9Var.e;
        es4Var.N = i8 == 0 ? -1 : i8 << 2;
        es4Var.O = i3;
        es4Var.P = i;
        this.d = new fs4(es4Var);
    }

    @Override // u6d
    public final boolean a(yd3 yd3Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int f = this.b.f(yd3Var, (int) Math.min(i2 - i, j2), true);
            if (f == -1) {
                j2 = 0;
            } else {
                this.g += f;
                j2 -= f;
            }
        }
        bx9 bx9Var = this.c;
        int i3 = bx9Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = bx9Var.b;
            String str = gmc.a;
            long b0 = j3 + gmc.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // u6d
    public final void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // u6d
    public final void c(int i, long j) {
        y6d y6dVar = new y6d(this.c, 1, i, j);
        this.a.w0(y6dVar);
        fs4 fs4Var = this.d;
        wbc wbcVar = this.b;
        wbcVar.g(fs4Var);
        wbcVar.d(y6dVar.e);
    }
}
