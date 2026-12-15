// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
