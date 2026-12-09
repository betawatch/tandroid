// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xf1 implements ve9 {
    public final /* synthetic */ gg1 a;

    public xf1(gg1 gg1Var) {
        this.a = gg1Var;
    }

    @Override // ve9
    public final void d(int i, View view) {
        boolean z = view instanceof cg1;
        gg1 gg1Var = this.a;
        if (!z) {
            if (view instanceof ag1) {
                gg1Var.d0(true);
                return;
            }
            return;
        }
        cg1 cg1Var = (cg1) view;
        TLRPC.TL_username tL_username = cg1Var.w;
        if (tL_username == null || cg1Var.r) {
            return;
        }
        if (tL_username.editable && gg1Var.y == 0) {
            gg1Var.b.C0(0);
            gg1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gg1Var.getResourceProvider(), gg1Var.getParentActivity());
        String M0 = kh6.M0(tL_username.active ? 2131743252 : 2131743259, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(tL_username.active ? 2131743250 : 2131743257, null);
        alertDialog$Builder.j(kh6.M0(tL_username.active ? 2131749063 : 2131745017, null), new zn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new zn0((byte) 20));
        alertDialog$Builder.o();
    }
}
