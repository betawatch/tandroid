// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z85 extends sc0 {
    public final /* synthetic */ db5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = db5Var;
    }

    @Override // sc0, pv8
    public final void c() {
        db5 db5Var = this.V;
        k5 k5Var = db5Var.n1;
        a95 a95Var = db5Var.l1;
        long dialogId = a95Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(dialogId));
            a95Var.H(null, ep5.m(k5Var.a, 0, Y1), ep5.m(k5Var.a, 1, Y1), false);
        }
    }
}
