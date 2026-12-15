// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn7 b;

    public /* synthetic */ vn7(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                xn7Var.A();
                break;
            case 1:
                xn7Var.a();
                break;
            default:
                xn7Var.p(true);
                break;
        }
    }
}
