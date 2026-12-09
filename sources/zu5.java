// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zu5 implements b7a {
    public final long a;
    public final long b;
    public final int c;
    public final yu5 d;

    public zu5(long j, long j2, long j3) {
        this.d = new yu5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = o3f.a(j3 - j2, j);
    }

    @Override // b7a
    public final long a() {
        return this.b;
    }

    @Override // b7a
    public final long b() {
        return this.a;
    }

    @Override // w6a
    public final boolean c() {
        return this.d.c();
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // b7a
    public final long e(long j) {
        yu5 yu5Var = this.d;
        qd qdVar = yu5Var.b;
        if (qdVar.b == 0) {
            return -9223372036854775807L;
        }
        return qdVar.i0(wkc.c(yu5Var.a, j));
    }

    @Override // w6a
    public final v6a f(long j) {
        return this.d.f(j);
    }

    @Override // b7a
    public final int g() {
        return this.c;
    }

    @Override // w6a
    public final long h() {
        return this.d.c;
    }
}
