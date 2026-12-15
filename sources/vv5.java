// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vv5 implements c8a {
    public final long a;
    public final long b;
    public final int c;
    public final uv5 d;

    public vv5(long j, long j2, long j3) {
        this.d = new uv5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = m5f.a(j3 - j2, j);
    }

    @Override // c8a
    public final long a() {
        return this.b;
    }

    @Override // c8a
    public final long b() {
        return this.a;
    }

    @Override // c8a
    public final long c(long j) {
        uv5 uv5Var = this.d;
        qd qdVar = uv5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.g0(nmc.c(uv5Var.a, j));
    }

    @Override // x7a
    public final boolean d() {
        return this.d.d();
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        return this.d.f(j);
    }

    @Override // c8a
    public final int g() {
        return this.c;
    }

    @Override // x7a
    public final long h() {
        return this.d.c;
    }
}
