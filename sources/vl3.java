// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vl3 extends m9a {
    public final /* synthetic */ zm3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl3(zm3 zm3Var, ul3 ul3Var) {
        super(ul3Var);
        this.e = zm3Var;
    }

    @Override // m9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.Q0 = null;
    }
}
