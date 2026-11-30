// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w58 extends o3a {
    public final /* synthetic */ z58 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w58(z58 z58Var, v58 v58Var) {
        super(v58Var);
        this.e = z58Var;
    }

    @Override // o3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
