// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wq5 implements vy9 {
    public final long a;
    public final long b;
    public final int c;
    public final vq5 d;

    public wq5(long j, long j2, long j3) {
        this.d = new vq5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = r4i.a(j3 - j2, j);
    }

    @Override // vy9
    public final long a() {
        return this.b;
    }

    @Override // vy9
    public final long b() {
        return this.a;
    }

    @Override // vy9
    public final long c(long j) {
        vq5 vq5Var = this.d;
        pe peVar = vq5Var.b;
        if (peVar.b == 0) {
            return -9223372036854775807L;
        }
        return peVar.s0(ojf.c(vq5Var.a, j));
    }

    @Override // qy9
    public final boolean d() {
        return this.d.d();
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        return this.d.f(j);
    }

    @Override // vy9
    public final int g() {
        return this.c;
    }

    @Override // qy9
    public final long h() {
        return this.d.c;
    }
}
