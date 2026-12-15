// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wz1 extends yfc {
    public final /* synthetic */ xz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(xz1 xz1Var, Context context, e eVar, mgc mgcVar, ayb aybVar) {
        super(context, eVar, mgcVar, aybVar);
        this.l1 = xz1Var;
    }

    @Override // yfc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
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
