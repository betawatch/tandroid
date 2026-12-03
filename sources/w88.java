// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w88 extends n6a {
    public final /* synthetic */ z88 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w88(z88 z88Var, v88 v88Var) {
        super(v88Var);
        this.e = z88Var;
    }

    @Override // n6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
