// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w92 implements i80 {
    public final /* synthetic */ o8[] a;
    public final /* synthetic */ z92 b;

    public w92(z92 z92Var, o8[] o8VarArr) {
        this.b = z92Var;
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
    public final void j(int i, int i2) {
        zv1 zv1Var = this.b.H;
        if (zv1Var != null) {
            zv1Var.getMessagesController().Y4(i, zv1Var.a());
            TLRPC.ChatFull chatFull = zv1Var.u8;
            TLRPC.UserFull userFull = zv1Var.v8;
            if (userFull == null && chatFull == null) {
                return;
            }
            zv1Var.h6();
            UndoView undoView = zv1Var.O3;
            if (undoView != null) {
                undoView.k(zv1Var.a(), i2, zv1Var.i(), Integer.valueOf(userFull != null ? userFull.ttl_period : chatFull.ttl_period), null, null);
            }
        }
    }

    @Override // i80
    public final void I() {
    }
}
