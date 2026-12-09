// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wt7 extends icc {
    public final /* synthetic */ xt7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt7(xt7 xt7Var, Activity activity, iwb iwbVar) {
        super(activity, iwbVar);
        this.x = xt7Var;
    }

    @Override // icc, fwb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(nwb.w0(nwb.L6, this.x.getResourceProvider()));
    }
}
