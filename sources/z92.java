// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z92 implements h80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ ca2 b;

    public z92(ca2 ca2Var, o8[] o8VarArr) {
        this.b = ca2Var;
        this.a = o8VarArr;
    }

    @Override // h80
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // h80
    public final void l(int i, int i2) {
        kw1 kw1Var = this.b.H;
        if (kw1Var != null) {
            kw1Var.getMessagesController().W4(i, kw1Var.a());
            TLRPC.ChatFull chatFull = kw1Var.s8;
            TLRPC.UserFull userFull = kw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            kw1Var.i6();
            UndoView undoView = kw1Var.N3;
            if (undoView != null) {
                undoView.k(kw1Var.a(), i2, kw1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // h80
    public final void B() {
    }
}
