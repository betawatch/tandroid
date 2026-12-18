// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class x9d extends r75 {
    public final /* synthetic */ oj2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9d(oj2 oj2Var, oj2 oj2Var2) {
        super(oj2Var, 1.0f);
        this.H = oj2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
