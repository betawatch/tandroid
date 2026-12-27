// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yj2 extends z85 {
    public final /* synthetic */ gk2 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj2(gk2 gk2Var, Activity activity, gk2 gk2Var2) {
        super(activity, gk2Var2);
        this.l1 = gk2Var;
    }

    @Override // z85
    public final void A0() {
        gk2 gk2Var = this.l1;
        gk2Var.getMessagesController().Q(gk2Var.getParentActivity(), gk2Var.n, gk2Var, new te1(this, (byte) 28));
    }
}
