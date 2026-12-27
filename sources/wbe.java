// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wbe extends d6 {
    public final /* synthetic */ ybe a;

    public wbe(ybe ybeVar) {
        this.a = ybeVar;
    }

    @Override // d6
    public final void b(int i) {
        yw5 yw5Var;
        ybe ybeVar = this.a;
        if (i == -1) {
            if (ybeVar.M >= 0) {
                yw5Var = ((e) ybeVar).parentLayout;
                if (yw5Var.getFragmentStack().size() == 1) {
                    ybeVar.P0();
                    return;
                }
            }
            ybeVar.finishFragment();
            return;
        }
        if (i == 2) {
            ybeVar.K0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
            TL_account.Password password = ybeVar.X;
            String M0 = (password == null || !password.has_password) ? qo6.M0(2131752521, null) : qo6.M0(2131752529, null);
            String M02 = qo6.M0(2131752528, null);
            String M03 = qo6.M0(2131754946, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            dfVar.V = M02;
            alertDialog$Builder.j(M03, new ryb(this, (byte) 15));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            ybeVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }
}
