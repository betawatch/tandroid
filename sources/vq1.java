// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vq1 extends m8 {
    public final /* synthetic */ s99 o;
    public final /* synthetic */ cw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq1(cw1 cw1Var, jg1 jg1Var, s99 s99Var) {
        super(jg1Var, -2, -2);
        this.p = cw1Var;
        this.o = s99Var;
    }

    @Override // m8
    public final void d(boolean z) {
        super.d(z);
        s99 s99Var = this.o;
        if (s99Var != null) {
            s99Var.a(z);
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cw1 cw1Var = this.p;
        if (cw1Var.i9 == this) {
            u31 u31Var = u31.x;
            u31 u31Var2 = cw1Var.C1;
            if (u31Var == u31Var2 && u31Var2 != null) {
                u31Var2.b();
                cw1Var.C1 = null;
            }
            cw1Var.i9 = null;
            cw1Var.n9 = null;
            cw1Var.m9 = null;
            cw1Var.C0.R = true;
            if (cw1Var.j9) {
                cw1Var.y6(false, true, 0.0f);
            } else {
                cw1Var.j9 = true;
            }
            os1 os1Var = cw1Var.a0;
            if (os1Var == null || os1Var.getEditField() == null) {
                return;
            }
            cw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
