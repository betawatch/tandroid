// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z79 extends v4a {
    public final /* synthetic */ b89 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z79(b89 b89Var, y79 y79Var) {
        super(y79Var);
        this.e = b89Var;
    }

    @Override // v4a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
