// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class va2 implements i99 {
    public final /* synthetic */ xa2 a;

    public va2(xa2 xa2Var) {
        this.a = xa2Var;
    }

    @Override // i99
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        xa2 xa2Var = this.a;
        ya2 ya2Var = xa2Var.i3;
        if (!(view instanceof rf1) || (tL_username = ((rf1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (ya2Var.fragmentView instanceof ScrollView) {
                ya2Var.a.smoothScrollTo(0, ya2Var.E.getTop() - hm.L(128.0f));
            }
            ya2Var.b.requestFocus();
            hm.E3(ya2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ya2Var.getResourceProvider(), xa2Var.getContext());
        String M0 = nd6.M0(tL_username.active ? 2131743287 : 2131743294, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(tL_username.active ? 2131743286 : 2131743293, null);
        alertDialog$Builder.j(nd6.M0(tL_username.active ? 2131749047 : 2131745049, null), new jf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new d32((byte) 9));
        alertDialog$Builder.o();
    }
}
