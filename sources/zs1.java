// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zs1 extends a2a {
    public final /* synthetic */ bw1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(bw1 bw1Var, Context context, bw1 bw1Var2, int i, long j, stb stbVar) {
        super(context, bw1Var2, i, j, stbVar);
        this.J = bw1Var;
    }

    @Override // a2a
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

    @Override // a2a
    public final boolean f(fa9 fa9Var) {
        int i;
        bw1 bw1Var = this.J;
        bw1Var.F3 = fa9Var;
        bw1Var.G3 = fa9Var != null;
        if (fa9Var == null) {
            hw6 mediaDataController = bw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            bw1Var.Jb(false);
            bw1Var.nd(0, 0, -1);
        }
        bw1Var.qd();
        bw1Var.dd();
        bw1Var.I3 = bw1Var.k0.getSearchField().getText().toString();
        hw6 mediaDataController2 = bw1Var.getMediaDataController();
        String str = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        mediaDataController2.a2(str, j, j2, i, 0, bw1Var.s4, false, bw1Var.D3, bw1Var.E3, (TextUtils.isEmpty(bw1Var.I3) && bw1Var.F3 == null) ? false : true, bw1Var.F3);
        ol.u1(bw1Var.k0.getSearchField());
        return true;
    }

    @Override // a2a
    public final void h(boolean z) {
        super.h(z);
        bw1 bw1Var = this.J;
        r7 r7Var = bw1Var.k0;
        g(r7Var != null && r7Var.w() && a() && bw1Var.J3 == null);
    }
}
