// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public xu4 b;

    public z67(c77 c77Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        xu4 xu4Var = this.b;
        if (xu4Var != null) {
            u67 u67Var = ((y67) xu4Var.b).n;
            u67Var.h = true;
            u67Var.p(true);
        }
    }
}
