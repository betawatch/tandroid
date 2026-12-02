// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vi0 implements u3a {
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

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        w3a w3aVar = new w3a(j, wi0.a(this.a.d(j), 0L, this.c, this.d, this.e, this.f));
        return new t3a(w3aVar, w3aVar);
    }

    @Override // u3a
    public final long h() {
        return this.b;
    }
}
