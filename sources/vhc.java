// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vhc extends d6 {
    public final /* synthetic */ xhc a;

    public vhc(xhc xhcVar) {
        this.a = xhcVar;
    }

    @Override // d6
    public final void b(int i) {
        ir5 ir5Var;
        xhc xhcVar = this.a;
        if (i == -1) {
            if (xhcVar.J >= 0) {
                ir5Var = ((e) xhcVar).parentLayout;
                if (ir5Var.getFragmentStack().size() == 1) {
                    xhcVar.I0();
                    return;
                }
            }
            xhcVar.finishFragment();
            return;
        }
        if (i == 2) {
            xhcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xhcVar.getParentActivity());
            TL_account.Password password = xhcVar.U;
            String M0 = (password == null || !password.has_password) ? ki6.M0(2131752553, null) : ki6.M0(2131752561, null);
            String M02 = ki6.M0(2131752560, null);
            String M03 = ki6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new h3c(this, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            xhcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
            }
        }
    }
}
