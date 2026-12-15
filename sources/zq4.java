// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zq4 implements kq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh9 b;

    public /* synthetic */ zq4(oh9 oh9Var, byte b) {
        this.a = b;
        this.b = oh9Var;
    }

    @Override // kq4
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        oh9 oh9Var = this.b;
        switch (b) {
            case 0:
                oh9Var.a = obj;
                throw new j1(this);
            default:
                oh9Var.a = obj;
                throw new j1(this);
        }
    }
}
