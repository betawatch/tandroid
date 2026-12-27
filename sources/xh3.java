// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xh3 implements aha {
    public final /* synthetic */ yh3 a;

    public xh3(yh3 yh3Var) {
        this.a = yh3Var;
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        yh3 yh3Var = this.a;
        long j2 = yh3Var.b;
        BigInteger valueOf = BigInteger.valueOf((yh3Var.d.i * j) / 1000000);
        long j3 = yh3Var.c;
        cha chaVar = new cha(j, ghe.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(yh3Var.f)).longValue() + j2) - 30000, yh3Var.b, j3 - 1));
        return new zga(chaVar, chaVar);
    }

    @Override // aha
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
