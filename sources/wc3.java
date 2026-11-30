// default package

import java.math.BigInteger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wc3 implements r2a {
    public final /* synthetic */ xc3 a;

    public wc3(xc3 xc3Var) {
        this.a = xc3Var;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
        xc3 xc3Var = this.a;
        long j2 = xc3Var.b;
        BigInteger valueOf = BigInteger.valueOf((xc3Var.d.i * j) / 1000000);
        long j3 = xc3Var.c;
        t2a t2aVar = new t2a(j, egc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(xc3Var.f)).longValue() + j2) - 30000, xc3Var.b, j3 - 1));
        return new q2a(t2aVar, t2aVar);
    }

    @Override // r2a
    public final long h() {
        return (this.a.f * 1000000) / r5.d.i;
    }
}
