// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wg2 extends q05 {
    public final /* synthetic */ eh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg2(eh2 eh2Var, Activity activity, eh2 eh2Var2) {
        super(activity, eh2Var2);
        this.i1 = eh2Var;
    }

    @Override // q05
    public final void z0() {
        eh2 eh2Var = this.i1;
        eh2Var.getMessagesController().Q(eh2Var.getParentActivity(), eh2Var.n, eh2Var, new fe1(this, (byte) 27));
    }
}
