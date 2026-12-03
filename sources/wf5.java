// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wf5 extends i86 {
    public final /* synthetic */ xf5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf5(xf5 xf5Var, xf5 xf5Var2, Activity activity, int i, int i2, rtb rtbVar) {
        super(i, i2, rtbVar, activity, xf5Var2);
        this.O2 = xf5Var;
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // ky0
    public final void i0() {
        this.O2.C0 = false;
    }
}
