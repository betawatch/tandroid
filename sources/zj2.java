// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zj2 extends a95 {
    public final /* synthetic */ hk2 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj2(hk2 hk2Var, Activity activity, hk2 hk2Var2) {
        super(activity, hk2Var2);
        this.l1 = hk2Var;
    }

    @Override // a95
    public final void A0() {
        hk2 hk2Var = this.l1;
        hk2Var.getMessagesController().Q(hk2Var.getParentActivity(), hk2Var.n, hk2Var, new ue1(this, (byte) 28));
    }
}
