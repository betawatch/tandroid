// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x98 implements by7, td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa8 b;

    public /* synthetic */ x98(wa8 wa8Var, byte b) {
        this.a = b;
        this.b = wa8Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        wa8 wa8Var = this.b;
        switch (b) {
            case 1:
                wa8Var.finishFragment();
                break;
            default:
                wa8Var.B0();
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        wa8 wa8Var = this.b;
        wa8Var.c0 = I0;
        fa8 fa8Var = wa8Var.h.b;
        int i = I0.a;
        int paddingTop = fa8Var.getPaddingTop();
        uu5 uu5Var = wa8Var.c0;
        fa8Var.setPadding(i, paddingTop, uu5Var.c, ul.M(72.0f) + uu5Var.d);
        fa8 fa8Var2 = wa8Var.n.b;
        int i2 = wa8Var.c0.a;
        int paddingTop2 = fa8Var2.getPaddingTop();
        uu5 uu5Var2 = wa8Var.c0;
        fa8Var2.setPadding(i2, paddingTop2, uu5Var2.c, ul.M(72.0f) + uu5Var2.d);
        FrameLayout frameLayout = wa8Var.Q;
        uu5 uu5Var3 = wa8Var.c0;
        frameLayout.setPadding(uu5Var3.a, 0, uu5Var3.c, uu5Var3.d);
        return zad.b;
    }
}
