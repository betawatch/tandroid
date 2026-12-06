// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xv3 extends zn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ fw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xv3(fw3 fw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = fw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        fw3 fw3Var = this.f0;
        switch (b) {
            case 0:
                fw3Var.invalidate();
                break;
            default:
                fw3Var.invalidate();
                break;
        }
    }
}
