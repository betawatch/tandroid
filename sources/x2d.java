// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x2d implements j4a {
    public final rt9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public x2d(rt9 rt9Var, int i, long j, long j2) {
        this.a = rt9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / rt9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    @Override // j4a
    public final i4a e(long j) {
        rt9 rt9Var = this.a;
        long j2 = this.d - 1;
        long j3 = gic.j((rt9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = rt9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        l4a l4aVar = new l4a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new i4a(l4aVar, l4aVar);
        }
        long j5 = j3 + 1;
        return new i4a(l4aVar, new l4a(i(j5), (i * j5) + j4));
    }

    @Override // j4a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = gic.a;
        return gic.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
