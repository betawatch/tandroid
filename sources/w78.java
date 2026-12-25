// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;

    public /* synthetic */ w78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                if (a88Var.j2) {
                    a88Var.j2 = false;
                    a88Var.b2.setLoading(false);
                    a88Var.W0();
                    break;
                }
                break;
            case 1:
                if (!a88Var.h2) {
                    a88Var.h2 = true;
                    a88Var.g2 = false;
                    a88Var.f2 = false;
                    a88Var.dismiss();
                    Runnable runnable = a88Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!a88Var.i2) {
                    a88Var.i2 = true;
                    Runnable runnable2 = a88Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                a88Var.V0();
                break;
            default:
                a88Var.dismiss();
                break;
        }
    }
}
