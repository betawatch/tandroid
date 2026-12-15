// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yg8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bh8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg8(bh8 bh8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bh8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = bh8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        bh8 bh8Var = this.c;
        switch (b) {
            case 0:
                bh8Var.r = f;
                ((bh8) obj).invalidate();
                break;
            default:
                bh8Var.n = f;
                ((bh8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bh8 bh8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bh8Var.r);
            default:
                return Float.valueOf(bh8Var.n);
        }
    }
}
