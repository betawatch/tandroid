// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ya6 extends k69 {
    public final /* synthetic */ bb6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya6(bb6 bb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = bb6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
