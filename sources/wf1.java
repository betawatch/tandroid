// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wf1 implements ph9 {
    public final /* synthetic */ fg1 a;

    public wf1(fg1 fg1Var) {
        this.a = fg1Var;
    }

    @Override // ph9
    public final void e(int i, View view) {
        boolean z = view instanceof bg1;
        fg1 fg1Var = this.a;
        if (!z) {
            if (view instanceof zf1) {
                fg1Var.d0(true);
                return;
            }
            return;
        }
        bg1 bg1Var = (bg1) view;
        TLRPC.TL_username tL_username = bg1Var.w;
        if (tL_username == null || bg1Var.r) {
            return;
        }
        if (tL_username.editable && fg1Var.y == 0) {
            fg1Var.b.E0(0);
            fg1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fg1Var.getResourceProvider(), fg1Var.getParentActivity());
        String M0 = wi6.M0(tL_username.active ? 2131743141 : 2131743148, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(tL_username.active ? 2131743139 : 2131743146, null);
        alertDialog$Builder.j(wi6.M0(tL_username.active ? 2131748997 : 2131744937, null), new ao((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new yn0((byte) 20));
        alertDialog$Builder.o();
    }
}
