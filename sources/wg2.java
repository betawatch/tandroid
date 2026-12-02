// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wg2 extends p05 {
    public final /* synthetic */ eh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg2(eh2 eh2Var, Activity activity, eh2 eh2Var2) {
        super(activity, eh2Var2);
        this.i1 = eh2Var;
    }

    @Override // p05
    public final void z0() {
        eh2 eh2Var = this.i1;
        eh2Var.getMessagesController().Q(eh2Var.getParentActivity(), eh2Var.n, eh2Var, new fe1(this, (byte) 27));
    }
}
