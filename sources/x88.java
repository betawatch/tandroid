// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x88 extends o6a {
    public final /* synthetic */ a98 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x88(a98 a98Var, w88 w88Var) {
        super(w88Var);
        this.e = a98Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
