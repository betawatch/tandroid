// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y92 implements z89 {
    public final /* synthetic */ aa2 a;

    public y92(aa2 aa2Var) {
        this.a = aa2Var;
    }

    @Override // z89
    public final void e(int i, View view) {
        TLRPC.TL_username tL_username;
        aa2 aa2Var = this.a;
        ba2 ba2Var = aa2Var.i3;
        if (!(view instanceof te1) || (tL_username = ((te1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (ba2Var.fragmentView instanceof ScrollView) {
                ba2Var.a.smoothScrollTo(0, ba2Var.E.getTop() - gl.M(128.0f));
            }
            ba2Var.b.requestFocus();
            gl.F3(ba2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.getResourceProvider(), aa2Var.getContext());
        String M0 = sc6.M0(tL_username.active ? 2131743311 : 2131743318, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(tL_username.active ? 2131743310 : 2131743317, null);
        alertDialog$Builder.j(sc6.M0(tL_username.active ? 2131749071 : 2131745073, null), new he((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new h22((byte) 7));
        alertDialog$Builder.o();
    }
}
