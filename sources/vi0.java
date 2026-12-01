// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vi0 implements t3a {
    public final xi0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public vi0(xi0 xi0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = xi0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        v3a v3aVar = new v3a(j, wi0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new s3a(v3aVar, v3aVar);
    }

    @Override // t3a
    public final long h() {
        return this.b;
    }
}
