// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yf5 extends k86 {
    public final /* synthetic */ zf5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf5(zf5 zf5Var, zf5 zf5Var2, Activity activity, int i, int i2, stb stbVar) {
        super(i, i2, stbVar, activity, zf5Var2);
        this.O2 = zf5Var;
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // ly0
    public final void i0() {
        this.O2.C0 = false;
    }
}
