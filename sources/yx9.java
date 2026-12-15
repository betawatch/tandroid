// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u89 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ yx9(u89 u89Var, Exception exc, byte b) {
        this.a = b;
        this.b = u89Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        u89 u89Var = this.b;
        switch (b) {
            case 0:
                ((iy9) u89Var.b).h(exc);
                break;
            default:
                iy9 iy9Var = (iy9) u89Var.b;
                iy9Var.m.a("recording segment interrupted in state=".concat(ss9.A(iy9Var.b0)), exc);
                int i = iy9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        iy9Var.E = true;
                        break;
                    }
                } else {
                    iy9Var.q();
                    break;
                }
                break;
        }
    }
}
