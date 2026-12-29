// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xpf extends u45 {
    public final /* synthetic */ xh2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpf(xh2 xh2Var, xh2 xh2Var2) {
        super(xh2Var, 1.0f);
        this.H = xh2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
