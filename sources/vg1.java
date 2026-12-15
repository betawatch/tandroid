// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vg1 extends o8 {
    public final /* synthetic */ ih1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg1(ih1 ih1Var, ug1 ug1Var) {
        super(ug1Var, -2, -2);
        this.p = ih1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ih1 ih1Var = this.p;
        if (ih1Var.H0 != this) {
            return;
        }
        e41.e();
        ih1Var.H0 = null;
    }
}
