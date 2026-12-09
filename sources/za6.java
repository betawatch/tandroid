// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class za6 extends u69 {
    public final /* synthetic */ cb6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za6(cb6 cb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = cb6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
