// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yo8 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bp8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo8(bp8 bp8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bp8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = bp8Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        byte b = this.b;
        bp8 bp8Var = this.c;
        switch (b) {
            case 0:
                bp8Var.r = f;
                ((bp8) obj).invalidate();
                break;
            default:
                bp8Var.n = f;
                ((bp8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bp8 bp8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bp8Var.r);
            default:
                return Float.valueOf(bp8Var.n);
        }
    }
}
