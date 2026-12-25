// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class zad extends y85 {
    public final /* synthetic */ qk2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zad(qk2 qk2Var, qk2 qk2Var2) {
        super(qk2Var, 1.0f);
        this.H = qk2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
