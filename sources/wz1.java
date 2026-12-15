// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wz1 extends agc {
    public final /* synthetic */ xz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(xz1 xz1Var, Context context, e eVar, ogc ogcVar, cyb cybVar) {
        super(context, eVar, ogcVar, cybVar);
        this.l1 = xz1Var;
    }

    @Override // agc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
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
