// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z92 implements fa9 {
    public final /* synthetic */ ba2 a;

    public z92(ba2 ba2Var) {
        this.a = ba2Var;
    }

    @Override // fa9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        ba2 ba2Var = this.a;
        ca2 ca2Var = ba2Var.i3;
        if (!(view instanceof te1) || (tL_username = ((te1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (ca2Var.fragmentView instanceof ScrollView) {
                ca2Var.a.smoothScrollTo(0, ca2Var.E.getTop() - hl.M(128.0f));
            }
            ca2Var.b.requestFocus();
            hl.F3(ca2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca2Var.getResourceProvider(), ba2Var.getContext());
        String M0 = xd6.M0(tL_username.active ? 2131743311 : 2131743318, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(tL_username.active ? 2131743310 : 2131743317, null);
        alertDialog$Builder.j(xd6.M0(tL_username.active ? 2131749071 : 2131745073, null), new ie((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new h22((byte) 9));
        alertDialog$Builder.o();
    }
}
