// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class za5 extends pc0 {
    public final /* synthetic */ dd5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = dd5Var;
    }

    @Override // pc0, jy8
    public final void c() {
        dd5 dd5Var = this.V;
        k5 k5Var = dd5Var.j1;
        ab5 ab5Var = dd5Var.h1;
        long dialogId = ab5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = yg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            ab5Var.H(null, cr5.m(k5Var.a, 0, X1), cr5.m(k5Var.a, 1, X1), false);
        }
    }
}
