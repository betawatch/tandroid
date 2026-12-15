// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zb6 extends r79 {
    public final /* synthetic */ cc6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb6(cc6 cc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = cc6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
