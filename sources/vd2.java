// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vd2 implements io9 {
    public final /* synthetic */ xd2 a;

    public vd2(xd2 xd2Var) {
        this.a = xd2Var;
    }

    @Override // io9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        xd2 xd2Var = this.a;
        yd2 yd2Var = xd2Var.l3;
        if (!(view instanceof wh1) || (tL_username = ((wh1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (yd2Var.fragmentView instanceof ScrollView) {
                yd2Var.a.smoothScrollTo(0, yd2Var.H.getTop() - cn.M(128.0f));
            }
            yd2Var.b.requestFocus();
            cn.I3(yd2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yd2Var.getResourceProvider(), xd2Var.getContext());
        String M0 = xo6.M0(tL_username.active ? 2131743110 : 2131743117, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(tL_username.active ? 2131743109 : 2131743116, null);
        alertDialog$Builder.j(xo6.M0(tL_username.active ? 2131748964 : 2131744906, null), new eg((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new b02((byte) 12));
        alertDialog$Builder.o();
    }
}
