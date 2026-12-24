// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zq1 extends o8 {
    public final /* synthetic */ hf9 p;
    public final /* synthetic */ zv1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq1(zv1 zv1Var, rg1 rg1Var, hf9 hf9Var) {
        super(rg1Var, -2, -2);
        this.q = zv1Var;
        this.p = hf9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        hf9 hf9Var = this.p;
        if (hf9Var != null) {
            hf9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.q;
        if (zv1Var.k9 == this) {
            b41 b41Var = b41.x;
            b41 b41Var2 = zv1Var.D1;
            if (b41Var == b41Var2 && b41Var2 != null) {
                b41Var2.b();
                zv1Var.D1 = null;
            }
            zv1Var.k9 = null;
            zv1Var.p9 = null;
            zv1Var.o9 = null;
            zv1Var.D0.R = true;
            if (zv1Var.l9) {
                zv1Var.x6(false, true, 0.0f);
            } else {
                zv1Var.l9 = true;
            }
            ps1 ps1Var = zv1Var.b0;
            if (ps1Var == null || ps1Var.getEditField() == null) {
                return;
            }
            zv1Var.b0.getEditField().setAllowDrawCursor(true);
        }
    }
}
