// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yg1 extends m8 {
    public final /* synthetic */ jh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(jh1 jh1Var, xg1 xg1Var) {
        super(xg1Var, -2, -2);
        this.p = jh1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        jh1 jh1Var = this.p;
        if (jh1Var.K0 != this) {
            return;
        }
        n41.e();
        jh1Var.K0 = null;
    }
}
