// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yq1 extends o8 {
    public final /* synthetic */ wu1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(wu1 wu1Var, xq1 xq1Var) {
        super(xq1Var, -2, -2);
        this.p = wu1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wu1 wu1Var = this.p;
        if (wu1Var.p9 == this) {
            wu1Var.p9 = null;
            wu1Var.u9 = null;
            wu1Var.t9 = null;
            wu1Var.G0.R = true;
            if (wu1Var.q9) {
                wu1Var.F6(false, true, 0.0f);
            } else {
                wu1Var.q9 = true;
            }
            xr1 xr1Var = wu1Var.e0;
            if (xr1Var == null || xr1Var.getEditField() == null) {
                return;
            }
            wu1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
