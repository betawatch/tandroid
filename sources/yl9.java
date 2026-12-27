// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yl9 extends gja {
    public final /* synthetic */ am9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl9(am9 am9Var, xl9 xl9Var) {
        super(xl9Var);
        this.e = am9Var;
    }

    @Override // gja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
