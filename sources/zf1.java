// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zf1 implements of9 {
    public final /* synthetic */ ig1 a;

    public zf1(ig1 ig1Var) {
        this.a = ig1Var;
    }

    @Override // of9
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
        String M0 = fi6.M0(tL_username.active ? 2131743222 : 2131743229, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(tL_username.active ? 2131743220 : 2131743227, null);
        alertDialog$Builder.j(fi6.M0(tL_username.active ? 2131749046 : 2131744987, null), new ao((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new ao0((byte) 20));
        alertDialog$Builder.o();
    }
}
