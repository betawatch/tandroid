// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xb6 extends p79 {
    public final /* synthetic */ ac6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb6(ac6 ac6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = ac6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
