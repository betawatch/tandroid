// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y1d implements t3a {
    public final bt9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y1d(bt9 bt9Var, int i, long j, long j2) {
        this.a = bt9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / bt9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        bt9 bt9Var = this.a;
        long j2 = this.d - 1;
        long j3 = jhc.j((bt9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = bt9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        v3a v3aVar = new v3a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new s3a(v3aVar, v3aVar);
        }
        long j5 = j3 + 1;
        return new s3a(v3aVar, new v3a(i(j5), (i * j5) + j4));
    }

    @Override // t3a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = jhc.a;
        return jhc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
