// default package

import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y4c extends sv2 {
    public dy6 d;
    public cx7 e;
    public p05 f;
    public final n95 h;

    public y4c(n95 n95Var, a1d a1dVar) {
        super(a1dVar);
        this.h = n95Var;
    }

    @Override // r95
    public final void J() {
        this.d.getClass();
        a1d a1dVar = (a1d) this.a;
        dy6 dy6Var = this.d;
        Objects.requireNonNull(dy6Var);
        a1dVar.f(new vj3(dy6Var, (byte) 2), true);
    }

    @Override // sv2, r95
    public final void Z(u95 u95Var) {
        ((a1d) this.a).f(new kh1(this, u95Var, (byte) 5), true);
    }

    @Override // sv2
    public final synchronized void e() {
        dy6 dy6Var = this.d;
        dy6Var.getClass();
        dy6Var.U0();
        super.e();
    }

    @Override // sv2
    public final int g() {
        int size;
        dy6 dy6Var = this.d;
        dy6Var.getClass();
        synchronized (dy6Var) {
            size = ((ArrayDeque) dy6Var.f).size();
        }
        return size;
    }

    @Override // sv2
    public final void j(final int i, final long j) {
        final p05 p05Var = this.f;
        p05Var.getClass();
        this.e.getClass();
        ((a1d) this.a).f(new z0d() { // from class: x4c
            @Override // z0d
            public final void run() {
                y4c y4cVar = y4c.this;
                int i2 = i;
                p05 p05Var2 = p05Var;
                long j2 = j;
                ix4 ix4Var = p05Var2.a;
                u95 u95Var = new u95(i2, -1, ix4Var.A, ix4Var.B);
                dy6 dy6Var = y4cVar.d;
                dy6Var.getClass();
                dy6Var.v(u95Var, j2);
                int i3 = p05Var2.a.A;
                LinkedHashMap linkedHashMap = re3.a;
                synchronized (re3.class) {
                }
            }
        }, true);
    }

    @Override // sv2
    public final void n(p05 p05Var, boolean z) {
        this.f = p05Var;
    }

    @Override // sv2
    public final void p(cx7 cx7Var) {
        this.e = cx7Var;
    }

    @Override // sv2
    public final void q(qi3 qi3Var) {
        this.d = new dy6(this.h, qi3Var, (a1d) this.a);
    }
}
