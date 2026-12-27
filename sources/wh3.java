// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wh3 implements bga {
    public final /* synthetic */ xh3 a;

    public wh3(xh3 xh3Var) {
        this.a = xh3Var;
    }

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        xh3 xh3Var = this.a;
        long j2 = xh3Var.b;
        BigInteger valueOf = BigInteger.valueOf((xh3Var.d.i * j) / 1000000);
        long j3 = xh3Var.c;
        dga dgaVar = new dga(j, ufe.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(xh3Var.f)).longValue() + j2) - 30000, xh3Var.b, j3 - 1));
        return new aga(dgaVar, dgaVar);
    }

    @Override // bga
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
