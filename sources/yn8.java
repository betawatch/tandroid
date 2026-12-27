// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yn8 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bo8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn8(bo8 bo8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bo8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = bo8Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        byte b = this.b;
        bo8 bo8Var = this.c;
        switch (b) {
            case 0:
                bo8Var.r = f;
                ((bo8) obj).invalidate();
                break;
            default:
                bo8Var.n = f;
                ((bo8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bo8 bo8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bo8Var.r);
            default:
                return Float.valueOf(bo8Var.n);
        }
    }
}
