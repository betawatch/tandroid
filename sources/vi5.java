// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vi5 extends gb6 {
    public final /* synthetic */ wi5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi5(wi5 wi5Var, wi5 wi5Var2, Activity activity, int i, int i2, wie wieVar) {
        super(i, i2, wieVar, activity, wi5Var2);
        this.R2 = wi5Var;
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // dz0
    public final void j0() {
        this.R2.F0 = false;
    }
}
