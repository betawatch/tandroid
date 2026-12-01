// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wi2 {
    public final ed0 a;
    public final a7c b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public wi2(int i, ed0 ed0Var, a7c a7cVar, boolean z) {
        int i2 = ed0Var.d;
        this.a = ed0Var;
        this.f = z;
        int a = ed0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        x1f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ed0Var.b * 1000000;
        long j2 = ed0Var.c;
        String str = jhc.a;
        this.e = jhc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = a7cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final v3a a(int i) {
        return new v3a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final s3a b(long j) {
        if (this.l == 0) {
            v3a v3aVar = new v3a(0L, this.m);
            return new s3a(v3aVar, v3aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = jhc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            v3a a = a(e);
            return new s3a(a, a);
        }
        v3a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new s3a(a2, a(i2)) : new s3a(a2, a2);
    }
}
