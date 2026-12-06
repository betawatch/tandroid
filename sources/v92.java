// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v92 implements c80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ y92 b;

    public v92(y92 y92Var, o8[] o8VarArr) {
        this.b = y92Var;
        this.a = o8VarArr;
    }

    @Override // c80
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // c80
    public final void p(int i, int i2) {
        gw1 gw1Var = this.b.H;
        if (gw1Var != null) {
            gw1Var.getMessagesController().W4(i, gw1Var.a());
            TLRPC.ChatFull chatFull = gw1Var.s8;
            TLRPC.UserFull userFull = gw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            gw1Var.i6();
            UndoView undoView = gw1Var.N3;
            if (undoView != null) {
                undoView.k(gw1Var.a(), i2, gw1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // c80
    public final void x() {
    }
}
