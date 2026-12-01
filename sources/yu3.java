// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yu3 extends gn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ gv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu3(gv3 gv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = gv3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        gv3 gv3Var = this.f0;
        switch (b) {
            case 0:
                gv3Var.invalidate();
                break;
            default:
                gv3Var.invalidate();
                break;
        }
    }
}
