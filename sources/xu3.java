// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xu3 extends gn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ fv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu3(fv3 fv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = fv3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        fv3 fv3Var = this.f0;
        switch (b) {
            case 0:
                fv3Var.invalidate();
                break;
            default:
                fv3Var.invalidate();
                break;
        }
    }
}
