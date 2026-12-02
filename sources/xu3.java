// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
