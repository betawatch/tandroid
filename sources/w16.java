// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w16 implements nga {
    public final long a;
    public final long b;
    public final int c;
    public final v16 d;

    public w16(long j, long j2, long j3) {
        this.d = new v16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = jhf.a(j3 - j2, j);
    }

    @Override // nga
    public final long a() {
        return this.b;
    }

    @Override // nga
    public final long b() {
        return this.a;
    }

    @Override // iga
    public final boolean c() {
        return this.d.c();
    }

    @Override // nga
    public final long d(long j) {
        v16 v16Var = this.d;
        re reVar = v16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(swc.c(v16Var.a, j));
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        return this.d.f(j);
    }

    @Override // nga
    public final int g() {
        return this.c;
    }

    @Override // iga
    public final long h() {
        return this.d.c;
    }
}
