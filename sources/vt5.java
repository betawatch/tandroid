// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vt5 implements h6a {
    public final long a;
    public final long b;
    public final int c;
    public final ut5 d;

    public vt5(long j, long j2, long j3) {
        this.d = new ut5(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = t2f.a(j3 - j2, j);
    }

    @Override // h6a
    public final long a() {
        return this.b;
    }

    @Override // h6a
    public final long b() {
        return this.a;
    }

    @Override // c6a
    public final boolean c() {
        return this.d.c();
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // h6a
    public final long e(long j) {
        ut5 ut5Var = this.d;
        rd rdVar = ut5Var.b;
        if (rdVar.b == 0) {
            return -9223372036854775807L;
        }
        return rdVar.i0(dkc.c(ut5Var.a, j));
    }

    @Override // c6a
    public final b6a f(long j) {
        return this.d.f(j);
    }

    @Override // h6a
    public final int g() {
        return this.c;
    }

    @Override // c6a
    public final long h() {
        return this.d.c;
    }
}
