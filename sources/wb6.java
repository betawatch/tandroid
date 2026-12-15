// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wb6 extends o79 {
    public final /* synthetic */ zb6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb6(zb6 zb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = zb6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
