// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x92 implements i80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ aa2 b;

    public x92(aa2 aa2Var, o8[] o8VarArr) {
        this.b = aa2Var;
        this.a = o8VarArr;
    }

    @Override // i80
    public final void dismiss() {
        o8 o8Var = this.a[0];
        if (o8Var != null) {
            o8Var.dismiss();
        }
    }

    @Override // i80
    public final void u(int i, int i2) {
        gw1 gw1Var = this.b.H;
        if (gw1Var != null) {
            gw1Var.getMessagesController().W4(i, gw1Var.a());
            TLRPC.ChatFull chatFull = gw1Var.s8;
            TLRPC.UserFull userFull = gw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            gw1Var.h6();
            UndoView undoView = gw1Var.N3;
            if (undoView != null) {
                undoView.k(gw1Var.a(), i2, gw1Var.h(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // i80
    public final void v() {
    }
}
