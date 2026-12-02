// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
