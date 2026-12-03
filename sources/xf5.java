// default package

import android.app.Activity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xf5 extends j86 {
    public final /* synthetic */ yf5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf5(yf5 yf5Var, yf5 yf5Var2, Activity activity, int i, int i2, stb stbVar) {
        super(i, i2, stbVar, activity, yf5Var2);
        this.O2 = yf5Var;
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
