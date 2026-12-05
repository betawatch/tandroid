// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zs1 extends g3a {
    public final /* synthetic */ bw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(bw1 bw1Var, Context context, bw1 bw1Var2, int i, long j, hvb hvbVar) {
        super(context, bw1Var2, i, j, hvbVar);
        this.J = bw1Var;
    }

    @Override // g3a
    public final void b(boolean z) {
        bw1 bw1Var = this.J;
        bw1Var.F5();
        bw1Var.D5();
        ht1 ht1Var = bw1Var.Vb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
    }

    @Override // g3a
    public final boolean f(nb9 nb9Var) {
        int i;
        bw1 bw1Var = this.J;
        bw1Var.F3 = nb9Var;
        bw1Var.G3 = nb9Var != null;
        if (nb9Var == null) {
            sw6 mediaDataController = bw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            bw1Var.Kb(false);
            bw1Var.od(0, 0, -1);
        }
        bw1Var.rd();
        bw1Var.ed();
        bw1Var.I3 = bw1Var.k0.getSearchField().getText().toString();
        sw6 mediaDataController2 = bw1Var.getMediaDataController();
        String str = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, bw1Var.s4, false, bw1Var.D3, bw1Var.E3, (TextUtils.isEmpty(bw1Var.I3) && bw1Var.F3 == null) ? false : true, bw1Var.F3);
        pl.v1(bw1Var.k0.getSearchField());
        return true;
    }

    @Override // g3a
    public final void h(boolean z) {
        super.h(z);
        bw1 bw1Var = this.J;
        s7 s7Var = bw1Var.k0;
        g(s7Var != null && s7Var.w() && a() && bw1Var.J3 == null);
    }
}
