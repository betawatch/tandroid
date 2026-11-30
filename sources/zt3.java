// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zt3 extends gn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ hu3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt3(hu3 hu3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = hu3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        hu3 hu3Var = this.f0;
        switch (b) {
            case 0:
                hu3Var.invalidate();
                break;
            default:
                hu3Var.invalidate();
                break;
        }
    }
}
