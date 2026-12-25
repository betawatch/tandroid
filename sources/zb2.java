// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zb2 implements t90 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ cc2 b;

    public zb2(cc2 cc2Var, o8[] o8VarArr) {
        this.b = cc2Var;
        this.a = o8VarArr;
    }

    @Override // t90
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // t90
    public final void f(int i, int i2) {
        wx1 wx1Var = this.b.K;
        if (wx1Var != null) {
            wx1Var.getMessagesController().b5(i, wx1Var.a());
            TLRPC.ChatFull chatFull = wx1Var.x8;
            TLRPC.UserFull userFull = wx1Var.y8;
            if (userFull == null && chatFull == null) {
                return;
            }
            wx1Var.o6();
            UndoView undoView = wx1Var.R3;
            if (undoView != null) {
                undoView.k(wx1Var.a(), i2, wx1Var.j(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // t90
    public final void l() {
    }
}
