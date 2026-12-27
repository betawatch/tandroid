// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zk9 extends gia {
    public final /* synthetic */ bl9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk9(bl9 bl9Var, yk9 yk9Var) {
        super(yk9Var);
        this.e = bl9Var;
    }

    @Override // gia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
