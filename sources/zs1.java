// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zs1 extends iz9 {
    public final /* synthetic */ zv1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(zv1 zv1Var, Context context, zv1 zv1Var2, int i, long j, wqb wqbVar) {
        super(context, zv1Var2, i, j, wqbVar);
        this.J = zv1Var;
    }

    @Override // iz9
    public final void b(boolean z) {
        zv1 zv1Var = this.J;
        zv1Var.F5();
        zv1Var.D5();
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.U9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ba = true;
            zv1Var.Sc();
        }
    }

    @Override // iz9
    public final boolean f(l79 l79Var) {
        int i;
        zv1 zv1Var = this.J;
        zv1Var.F3 = l79Var;
        zv1Var.G3 = l79Var != null;
        if (l79Var == null) {
            iu6 mediaDataController = zv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            zv1Var.Jb(false);
            zv1Var.od(0, 0, -1);
        }
        zv1Var.rd();
        zv1Var.ed();
        zv1Var.I3 = zv1Var.k0.getSearchField().getText().toString();
        iu6 mediaDataController2 = zv1Var.getMediaDataController();
        String str = zv1Var.I3;
        long j = zv1Var.l6;
        long j2 = zv1Var.d7;
        i = ((e) zv1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, zv1Var.s4, false, zv1Var.D3, zv1Var.E3, (TextUtils.isEmpty(zv1Var.I3) && zv1Var.F3 == null) ? false : true, zv1Var.F3);
        hm.t1(zv1Var.k0.getSearchField());
        return true;
    }

    @Override // iz9
    public final void h(boolean z) {
        super.h(z);
        zv1 zv1Var = this.J;
        r7 r7Var = zv1Var.k0;
        g(r7Var != null && r7Var.w() && a() && zv1Var.J3 == null);
    }
}
