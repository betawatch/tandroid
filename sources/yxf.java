// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yxf extends e05 {
    public final /* synthetic */ pf2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxf(pf2 pf2Var, pf2 pf2Var2) {
        super(pf2Var, 1.0f);
        this.H = pf2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
