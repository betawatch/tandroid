// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wz1 extends hdc {
    public final /* synthetic */ xz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(xz1 xz1Var, Context context, e eVar, vdc vdcVar, nvb nvbVar) {
        super(context, eVar, vdcVar, nvbVar);
        this.l1 = xz1Var;
    }

    @Override // hdc, qy0, android.app.Dialog, android.content.DialogInterface, dh0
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
