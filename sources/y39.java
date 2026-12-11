// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y39 extends gs4 {
    public final m0a b;
    public final yq3 c;
    public final AtomicBoolean d;

    public y39(m0a m0aVar) {
        super(m0aVar);
        this.b = m0aVar;
        this.c = new yq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // gs4, dac
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        h().a(j, i, i2, i3, cacVar);
    }

    @Override // gs4, dac
    public final void b(o58 o58Var, int i, int i2) {
        h().b(o58Var, i, i2);
    }

    @Override // gs4, dac
    public final int c(g93 g93Var, int i, boolean z) {
        return h().c(g93Var, i, z);
    }

    @Override // gs4, dac
    public final void e(int i, o58 o58Var) {
        h().e(i, o58Var);
    }

    @Override // gs4, dac
    public final int f(g93 g93Var, int i, boolean z) {
        return h().f(g93Var, i, z);
    }

    public final dac h() {
        return this.d.get() ? this.c : this.b;
    }
}
