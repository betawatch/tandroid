// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xg8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ah8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg8(ah8 ah8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ah8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = ah8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        ah8 ah8Var = this.c;
        switch (b) {
            case 0:
                ah8Var.r = f;
                ((ah8) obj).invalidate();
                break;
            default:
                ah8Var.n = f;
                ((ah8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ah8 ah8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(ah8Var.r);
            default:
                return Float.valueOf(ah8Var.n);
        }
    }
}
