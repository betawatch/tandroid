// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb8 implements sz7, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc8 b;

    public /* synthetic */ vb8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 1:
                uc8Var.finishFragment();
                break;
            default:
                uc8Var.C0();
                break;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        uc8 uc8Var = this.b;
        uc8Var.c0 = I0;
        dc8 dc8Var = uc8Var.h.b;
        int i = I0.a;
        int paddingTop = dc8Var.getPaddingTop();
        sw5 sw5Var = uc8Var.c0;
        dc8Var.setPadding(i, paddingTop, sw5Var.c, bm.M(72.0f) + sw5Var.d);
        dc8 dc8Var2 = uc8Var.n.b;
        int i2 = uc8Var.c0.a;
        int paddingTop2 = dc8Var2.getPaddingTop();
        sw5 sw5Var2 = uc8Var.c0;
        dc8Var2.setPadding(i2, paddingTop2, sw5Var2.c, bm.M(72.0f) + sw5Var2.d);
        FrameLayout frameLayout = uc8Var.Q;
        sw5 sw5Var3 = uc8Var.c0;
        frameLayout.setPadding(sw5Var3.a, 0, sw5Var3.c, sw5Var3.d);
        return edd.b;
    }
}
