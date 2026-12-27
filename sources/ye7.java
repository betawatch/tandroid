// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ye7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public jc5 b;

    public ye7(bf7 bf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        jc5 jc5Var = this.b;
        if (jc5Var != null) {
            te7 te7Var = ((xe7) jc5Var.b).n;
            te7Var.h = true;
            te7Var.p(true);
        }
    }
}
