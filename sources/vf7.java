// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public lo4 b;

    public vf7(yf7 yf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        lo4 lo4Var = this.b;
        if (lo4Var != null) {
            qf7 qf7Var = ((uf7) lo4Var.b).n;
            qf7Var.h = true;
            qf7Var.p(true);
        }
    }
}
