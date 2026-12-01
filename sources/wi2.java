// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wi2 {
    public final ed0 a;
    public final c7c b;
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

    public wi2(int i, ed0 ed0Var, c7c c7cVar, boolean z) {
        int i2 = ed0Var.d;
        this.a = ed0Var;
        this.f = z;
        int a = ed0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        y1f.f(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = ed0Var.b * 1000000;
        long j2 = ed0Var.c;
        String str = mhc.a;
        this.e = mhc.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = c7cVar;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final w3a a(int i) {
        return new w3a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final t3a b(long j) {
        if (this.l == 0) {
            w3a w3aVar = new w3a(0L, this.m);
            return new t3a(w3aVar, w3aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = mhc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            w3a a = a(e);
            return new t3a(a, a);
        }
        w3a a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new t3a(a2, a(i2)) : new t3a(a2, a2);
    }
}
