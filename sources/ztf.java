// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ztf implements f7a {
    public final vn2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ztf(vn2 vn2Var, int i, long j, long j2) {
        this.a = vn2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / vn2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // f7a
    public final boolean d() {
        return true;
    }

    @Override // f7a
    public final boolean e() {
        return false;
    }

    @Override // f7a
    public final e7a f(long j) {
        vn2 vn2Var = this.a;
        long j2 = this.d - 1;
        long k = t7f.k((vn2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = vn2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        h7a h7aVar = new h7a(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new e7a(h7aVar, h7aVar);
        }
        long j4 = k + 1;
        return new e7a(h7aVar, new h7a(i(j4), (i * j4) + j3));
    }

    @Override // f7a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = t7f.a;
        return t7f.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
