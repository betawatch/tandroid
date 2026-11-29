// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zg2 extends uz4 {
    public final /* synthetic */ hh2 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg2(hh2 hh2Var, Activity activity, hh2 hh2Var2) {
        super(activity, hh2Var2);
        this.m1 = hh2Var;
    }

    @Override // uz4
    public final void F0() {
        hh2 hh2Var = this.m1;
        hh2Var.getMessagesController().Q(hh2Var.getParentActivity(), hh2Var.n, hh2Var, new yc1(this, (byte) 29));
    }
}
