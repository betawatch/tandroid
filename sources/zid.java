// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zid implements iga {
    public final qq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public zid(qq2 qq2Var, int i, long j, long j2) {
        this.a = qq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        qq2 qq2Var = this.a;
        long j2 = this.d - 1;
        long k = swc.k((qq2Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = qq2Var.c;
        long j3 = this.c;
        long i2 = i(k);
        kga kgaVar = new kga(i2, (i * k) + j3);
        if (i2 >= j || k == j2) {
            return new hga(kgaVar, kgaVar);
        }
        long j4 = k + 1;
        return new hga(kgaVar, new kga(i(j4), (i * j4) + j3));
    }

    @Override // iga
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = swc.a;
        return swc.g0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
