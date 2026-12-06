// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class we8 extends ko {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ze8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(ze8 ze8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ze8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = ze8Var;
                break;
        }
    }

    @Override // ko
    public final void b(Object obj, float f) {
        byte b = this.b;
        ze8 ze8Var = this.c;
        switch (b) {
            case 0:
                ze8Var.r = f;
                ((ze8) obj).invalidate();
                break;
            default:
                ze8Var.n = f;
                ((ze8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ze8 ze8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(ze8Var.r);
            default:
                return Float.valueOf(ze8Var.n);
        }
    }
}
