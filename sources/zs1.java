// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zs1 extends z1a {
    public final /* synthetic */ bw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(bw1 bw1Var, Context context, bw1 bw1Var2, int i, long j, rtb rtbVar) {
        super(context, bw1Var2, i, j, rtbVar);
        this.J = bw1Var;
    }

    @Override // z1a
    public final void b(boolean z) {
        bw1 bw1Var = this.J;
        bw1Var.F5();
        bw1Var.D5();
        ht1 ht1Var = bw1Var.Qb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
    }

    @Override // z1a
    public final boolean f(ea9 ea9Var) {
        int i;
        bw1 bw1Var = this.J;
        bw1Var.F3 = ea9Var;
        bw1Var.G3 = ea9Var != null;
        if (ea9Var == null) {
            gw6 mediaDataController = bw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            bw1Var.Jb(false);
            bw1Var.nd(0, 0, -1);
        }
        bw1Var.qd();
        bw1Var.dd();
        bw1Var.I3 = bw1Var.k0.getSearchField().getText().toString();
        gw6 mediaDataController2 = bw1Var.getMediaDataController();
        String str = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, bw1Var.s4, false, bw1Var.D3, bw1Var.E3, (TextUtils.isEmpty(bw1Var.I3) && bw1Var.F3 == null) ? false : true, bw1Var.F3);
        ol.u1(bw1Var.k0.getSearchField());
        return true;
    }

    @Override // z1a
    public final void h(boolean z) {
        super.h(z);
        bw1 bw1Var = this.J;
        r7 r7Var = bw1Var.k0;
        g(r7Var != null && r7Var.w() && a() && bw1Var.J3 == null);
    }
}
