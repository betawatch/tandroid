// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wz1 extends wfc {
    public final /* synthetic */ xz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(xz1 xz1Var, Context context, e eVar, kgc kgcVar, yxb yxbVar) {
        super(context, eVar, kgcVar, yxbVar);
        this.l1 = xz1Var;
    }

    @Override // wfc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.k(false);
        }
    }
}
