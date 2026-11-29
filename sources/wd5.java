// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wd5 extends j66 {
    public final /* synthetic */ xd5 S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd5(xd5 xd5Var, xd5 xd5Var2, Activity activity, int i, int i2, wqb wqbVar) {
        super(i, i2, wqbVar, activity, xd5Var2);
        this.S2 = xd5Var;
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override // my0
    public final void w() {
        this.S2.C0 = false;
    }
}
