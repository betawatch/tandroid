// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yv5 implements f8a {
    public final long a;
    public final long b;
    public final int c;
    public final xv5 d;

    public yv5(long j, long j2, long j3) {
        this.d = new xv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = q5f.a(j3 - j2, j);
    }

    @Override // f8a
    public final long a() {
        return this.b;
    }

    @Override // f8a
    public final long b() {
        return this.a;
    }

    @Override // f8a
    public final long c(long j) {
        xv5 xv5Var = this.d;
        qd qdVar = xv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(smc.c(xv5Var.a, j));
    }

    @Override // a8a
    public final boolean d() {
        return this.d.d();
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        return this.d.f(j);
    }

    @Override // f8a
    public final int g() {
        return this.c;
    }

    @Override // a8a
    public final long h() {
        return this.d.c;
    }
}
