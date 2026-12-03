// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
