// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r89 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ vx9(r89 r89Var, Exception exc, byte b) {
        this.a = b;
        this.b = r89Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        r89 r89Var = this.b;
        switch (b) {
            case 0:
                ((fy9) r89Var.b).h(exc);
                break;
            default:
                fy9 fy9Var = (fy9) r89Var.b;
                fy9Var.m.a("recording segment interrupted in state=".concat(ps9.A(fy9Var.b0)), exc);
                int i = fy9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        fy9Var.E = true;
                        break;
                    }
                } else {
                    fy9Var.q();
                    break;
                }
                break;
        }
    }
}
