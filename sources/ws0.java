// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ws0 {
    public final /* synthetic */ zs0 a;

    public ws0(zs0 zs0Var) {
        this.a = zs0Var;
    }

    public final void a() {
        y35 y35Var;
        zs0 zs0Var = this.a;
        us0 us0Var = zs0Var.n;
        y35Var = ((e) zs0Var).glassEngine;
        y35Var.g();
        f6a f6aVar = zs0Var.c;
        if (f6aVar != null) {
            f6aVar.invalidate();
        }
        if (zs0Var.s == null) {
            am.r(us0Var);
            am.g3(us0Var, 300L);
        }
    }
}
