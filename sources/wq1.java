// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wq1 extends m8 {
    public final /* synthetic */ ov1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq1(ov1 ov1Var, uq1 uq1Var) {
        super(uq1Var, -2, -2);
        this.o = ov1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ov1 ov1Var = this.o;
        if (ov1Var.i9 == this) {
            ov1Var.i9 = null;
            ov1Var.n9 = null;
            ov1Var.m9 = null;
            ov1Var.C0.R = true;
            if (ov1Var.j9) {
                ov1Var.x6(false, true, 0.0f);
            } else {
                ov1Var.j9 = true;
            }
            as1 as1Var = ov1Var.a0;
            if (as1Var == null || as1Var.getEditField() == null) {
                return;
            }
            ov1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
