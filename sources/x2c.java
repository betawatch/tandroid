// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x2c extends pu2 {
    public sw6 d;
    public rv7 e;
    public kz4 f;
    public final e85 h;

    public x2c(e85 e85Var, pyc pycVar) {
        super(pycVar);
        this.h = e85Var;
    }

    @Override // i85
    public final void G() {
        this.d.getClass();
        pyc pycVar = (pyc) this.a;
        sw6 sw6Var = this.d;
        Objects.requireNonNull(sw6Var);
        pycVar.f(new ri3(sw6Var, (byte) 2), true);
    }

    @Override // pu2
    public final synchronized void e() {
        sw6 sw6Var = this.d;
        sw6Var.getClass();
        sw6Var.O0();
        super.e();
    }

    @Override // pu2
    public final int g() {
        int size;
        sw6 sw6Var = this.d;
        sw6Var.getClass();
        synchronized (sw6Var) {
            size = ((ArrayDeque) sw6Var.f).size();
        }
        return size;
    }

    @Override // pu2, i85
    public final void g0(l85 l85Var) {
        ((pyc) this.a).f(new mg1(this, l85Var, (byte) 5), true);
    }

    @Override // pu2
    public final void j(final int i, final long j) {
        final kz4 kz4Var = this.f;
        kz4Var.getClass();
        this.e.getClass();
        ((pyc) this.a).f(new oyc() { // from class: w2c
            @Override // oyc
            public final void run() {
                x2c x2cVar = x2c.this;
                int i2 = i;
                kz4 kz4Var2 = kz4Var;
                long j2 = j;
                ew4 ew4Var = kz4Var2.a;
                l85 l85Var = new l85(i2, -1, ew4Var.A, ew4Var.B);
                sw6 sw6Var = x2cVar.d;
                sw6Var.getClass();
                sw6Var.v(l85Var, j2);
                int i3 = kz4Var2.a.A;
                LinkedHashMap linkedHashMap = nd3.a;
                synchronized (nd3.class) {
                }
            }
        }, true);
    }

    @Override // pu2
    public final void n(kz4 kz4Var, boolean z) {
        this.f = kz4Var;
    }

    @Override // pu2
    public final void p(rv7 rv7Var) {
        this.e = rv7Var;
    }

    @Override // pu2
    public final void q(lh3 lh3Var) {
        this.d = new sw6(this.h, lh3Var, (pyc) this.a);
    }
}
