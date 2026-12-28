// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xc9 extends m9a {
    public final /* synthetic */ zc9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc9(zc9 zc9Var, wc9 wc9Var) {
        super(wc9Var);
        this.e = zc9Var;
    }

    @Override // m9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
