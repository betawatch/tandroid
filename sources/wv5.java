// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wv5 implements d8a {
    public final long a;
    public final long b;
    public final int c;
    public final vv5 d;

    public wv5(long j, long j2, long j3) {
        this.d = new vv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = o5f.a(j3 - j2, j);
    }

    @Override // d8a
    public final long a() {
        return this.b;
    }

    @Override // d8a
    public final long b() {
        return this.a;
    }

    @Override // d8a
    public final long c(long j) {
        vv5 vv5Var = this.d;
        qd qdVar = vv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(pmc.c(vv5Var.a, j));
    }

    @Override // y7a
    public final boolean d() {
        return this.d.d();
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        return this.d.f(j);
    }

    @Override // d8a
    public final int g() {
        return this.c;
    }

    @Override // y7a
    public final long h() {
        return this.d.c;
    }
}
