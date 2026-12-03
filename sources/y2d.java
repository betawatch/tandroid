// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class y2d implements k4a {
    public final st9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y2d(st9 st9Var, int i, long j, long j2) {
        this.a = st9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / st9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        st9 st9Var = this.a;
        long j2 = this.d - 1;
        long j3 = hic.j((st9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = st9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        m4a m4aVar = new m4a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new j4a(m4aVar, m4aVar);
        }
        long j5 = j3 + 1;
        return new j4a(m4aVar, new m4a(i(j5), (i * j5) + j4));
    }

    @Override // k4a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = hic.a;
        return hic.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
