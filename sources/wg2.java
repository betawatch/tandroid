// default package

import android.app.Activity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
