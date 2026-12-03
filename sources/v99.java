// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
