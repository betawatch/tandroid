// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yf5 extends z76 {
    public final /* synthetic */ zf5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf5(zf5 zf5Var, zf5 zf5Var2, Activity activity, int i, int i2, wue wueVar) {
        super(i, i2, wueVar, activity, zf5Var2);
        this.R2 = zf5Var;
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // sy0
    public final void i0() {
        this.R2.F0 = false;
    }
}
