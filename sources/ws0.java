// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ws0 {
    public final /* synthetic */ zs0 a;

    public ws0(zs0 zs0Var) {
        this.a = zs0Var;
    }

    public final void a() {
        y35 y35Var;
        zs0 zs0Var = this.a;
        ts0 ts0Var = zs0Var.n;
        y35Var = ((e) zs0Var).glassEngine;
        y35Var.g();
        pu puVar = zs0Var.c;
        if (puVar != null) {
            puVar.invalidate();
        }
        if (zs0Var.s == null) {
            bm.r(ts0Var);
            bm.g3(ts0Var, 300L);
        }
    }
}
