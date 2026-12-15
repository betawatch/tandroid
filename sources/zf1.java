// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zf1 implements uf9 {
    public final /* synthetic */ ig1 a;

    public zf1(ig1 ig1Var) {
        this.a = ig1Var;
    }

    @Override // uf9
    public final void c(int i, View view) {
        boolean z = view instanceof eg1;
        ig1 ig1Var = this.a;
        if (!z) {
            if (view instanceof cg1) {
                ig1Var.e0(true);
                return;
            }
            return;
        }
        eg1 eg1Var = (eg1) view;
        TLRPC.TL_username tL_username = eg1Var.w;
        if (tL_username == null || eg1Var.r) {
            return;
        }
        if (tL_username.editable && ig1Var.y == 0) {
            ig1Var.b.D0(0);
            ig1Var.e0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ig1Var.getResourceProvider(), ig1Var.getParentActivity());
        String M0 = ki6.M0(tL_username.active ? 2131743222 : 2131743229, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(tL_username.active ? 2131743220 : 2131743227, null);
        alertDialog$Builder.j(ki6.M0(tL_username.active ? 2131749046 : 2131744987, null), new ao((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752564, null), new ao0((byte) 20));
        alertDialog$Builder.o();
    }
}
