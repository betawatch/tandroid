// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zuc extends d15 {
    public final /* synthetic */ em1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zuc(em1 em1Var, em1 em1Var2) {
        super(em1Var, 1.0f);
        this.E = em1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
