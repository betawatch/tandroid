// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vxf implements b9a {
    public final wn2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public vxf(wn2 wn2Var, int i, long j, long j2) {
        this.a = wn2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / wn2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // b9a
    public final boolean d() {
        return true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        wn2 wn2Var = this.a;
        long j2 = this.d - 1;
        long k = lbf.k((wn2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = wn2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        d9a d9aVar = new d9a(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new a9a(d9aVar, d9aVar);
        }
        long j4 = k + 1;
        return new a9a(d9aVar, new d9a(i(j4), (i * j4) + j3));
    }

    @Override // b9a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = lbf.a;
        return lbf.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
