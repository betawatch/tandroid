// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r58 b;
    public final /* synthetic */ ny9 c;

    public /* synthetic */ w48(r58 r58Var, ny9 ny9Var, byte b) {
        this.a = b;
        this.b = r58Var;
        this.c = ny9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny9 ny9Var = this.c;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.x0(ny9Var, true);
                break;
            default:
                r58Var.v0(ny9Var);
                break;
        }
    }
}
