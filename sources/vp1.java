// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vp1 implements j70 {
    public final /* synthetic */ ov1 a;

    public vp1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // j70
    public final void E(int i, int i2) {
        ov1 ov1Var = this.a;
        ov1Var.getMessagesController().V4(i, ov1Var.l6);
        if (ov1Var.t8 == null && ov1Var.s8 == null) {
            return;
        }
        ov1Var.i6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        long j = ov1Var.l6;
        TLRPC.User user = ov1Var.f;
        TLRPC.UserFull userFull = ov1Var.t8;
        undoView.k(j, i2, user, Integer.valueOf(userFull != null ? userFull.ttl_period : ov1Var.s8.ttl_period), null, null);
    }

    @Override // j70
    public final void dismiss() {
        m8 m8Var = this.a.i9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override // j70
    public final void G() {
    }
}
