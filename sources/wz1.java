// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wz1 extends wdc {
    public final /* synthetic */ xz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(xz1 xz1Var, Context context, e eVar, kec kecVar, ewb ewbVar) {
        super(context, eVar, kecVar, ewbVar);
        this.l1 = xz1Var;
    }

    @Override // wdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.o(false);
        }
    }
}
