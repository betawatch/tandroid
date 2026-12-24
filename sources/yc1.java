// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yc1 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ zc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc1(zc1 zc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = zc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        zc1 zc1Var = this.f0;
        switch (b) {
            case 0:
                zc1Var.invalidateSelf();
                break;
            default:
                zc1Var.invalidateSelf();
                break;
        }
    }
}
