// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yu3 extends io {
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
