// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xi5 extends kb6 {
    public final /* synthetic */ yi5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi5(yi5 yi5Var, yi5 yi5Var2, Activity activity, int i, int i2, ule uleVar) {
        super(i, i2, uleVar, activity, yi5Var2);
        this.R2 = yi5Var;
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
