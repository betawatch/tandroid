// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x92 implements h80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ aa2 b;

    public x92(aa2 aa2Var, o8[] o8VarArr) {
        this.b = aa2Var;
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
    public final void p(int i, int i2) {
        hw1 hw1Var = this.b.H;
        if (hw1Var != null) {
            hw1Var.getMessagesController().W4(i, hw1Var.a());
            TLRPC.ChatFull chatFull = hw1Var.s8;
            TLRPC.UserFull userFull = hw1Var.t8;
            if (userFull == null && chatFull == null) {
                return;
            }
            hw1Var.j6();
            UndoView undoView = hw1Var.N3;
            if (undoView != null) {
                undoView.k(hw1Var.a(), i2, hw1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // h80
    public final void v() {
    }
}
