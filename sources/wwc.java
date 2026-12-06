// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wwc extends t15 {
    public final /* synthetic */ km1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwc(km1 km1Var, km1 km1Var2) {
        super(km1Var, 1.0f);
        this.E = km1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
