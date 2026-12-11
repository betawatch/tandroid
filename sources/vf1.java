// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vf1 implements me9 {
    public final /* synthetic */ eg1 a;

    public vf1(eg1 eg1Var) {
        this.a = eg1Var;
    }

    @Override // me9
    public final void d(int i, View view) {
        boolean z = view instanceof ag1;
        eg1 eg1Var = this.a;
        if (!z) {
            if (view instanceof yf1) {
                eg1Var.e0(true);
                return;
            }
            return;
        }
        ag1 ag1Var = (ag1) view;
        TLRPC.TL_username tL_username = ag1Var.w;
        if (tL_username == null || ag1Var.r) {
            return;
        }
        if (tL_username.editable && eg1Var.y == 0) {
            eg1Var.b.C0(0);
            eg1Var.e0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eg1Var.getResourceProvider(), eg1Var.getParentActivity());
        String M0 = jh6.M0(tL_username.active ? 2131743238 : 2131743245, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(tL_username.active ? 2131743236 : 2131743243, null);
        alertDialog$Builder.j(jh6.M0(tL_username.active ? 2131749055 : 2131745003, null), new zn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new ao0((byte) 20));
        alertDialog$Builder.o();
    }
}
