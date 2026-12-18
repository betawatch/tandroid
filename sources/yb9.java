// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yb9 extends sw4 {
    public final m9a b;
    public final eu3 c;
    public final AtomicBoolean d;

    public yb9(m9a m9aVar) {
        super(m9aVar);
        this.b = m9aVar;
        this.c = new eu3();
        this.d = new AtomicBoolean(false);
    }

    @Override // sw4, rkc
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        h().a(j, i, i2, i3, qkcVar);
    }

    @Override // sw4, rkc
    public final void b(jd8 jd8Var, int i, int i2) {
        h().b(jd8Var, i, i2);
    }

    @Override // sw4, rkc
    public final int c(ab3 ab3Var, int i, boolean z) {
        return h().c(ab3Var, i, z);
    }

    @Override // sw4, rkc
    public final void e(int i, jd8 jd8Var) {
        h().e(i, jd8Var);
    }

    @Override // sw4, rkc
    public final int f(ab3 ab3Var, int i, boolean z) {
        return h().f(ab3Var, i, z);
    }

    public final rkc h() {
        return this.d.get() ? this.c : this.b;
    }
}
