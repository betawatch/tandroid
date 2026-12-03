// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v99 extends o6a {
    public final /* synthetic */ x99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v99(x99 x99Var, u99 u99Var) {
        super(u99Var);
        this.e = x99Var;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
