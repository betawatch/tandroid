// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xs1 extends o8 {
    public final /* synthetic */ bm9 p;
    public final /* synthetic */ yx1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(yx1 yx1Var, mi1 mi1Var, bm9 bm9Var) {
        super(mi1Var, -2, -2);
        this.q = yx1Var;
        this.p = bm9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        bm9 bm9Var = this.p;
        if (bm9Var != null) {
            bm9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yx1 yx1Var = this.q;
        if (yx1Var.o9 == this) {
            w51 w51Var = w51.x;
            w51 w51Var2 = yx1Var.G1;
            if (w51Var == w51Var2 && w51Var2 != null) {
                w51Var2.b();
                yx1Var.G1 = null;
            }
            yx1Var.o9 = null;
            yx1Var.t9 = null;
            yx1Var.s9 = null;
            yx1Var.G0.R = true;
            if (yx1Var.p9) {
                yx1Var.E6(false, true, 0.0f);
            } else {
                yx1Var.p9 = true;
            }
            lu1 lu1Var = yx1Var.e0;
            if (lu1Var == null || lu1Var.getEditField() == null) {
                return;
            }
            yx1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
