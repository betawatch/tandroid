// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n13 b;

    public /* synthetic */ y03(n13 n13Var, byte b) {
        this.a = b;
        this.b = n13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n13 n13Var = this.b;
        switch (b) {
            case 0:
                n13Var.c0 = null;
                break;
            case 1:
                n13Var.A.f0(null);
                kd8 kd8Var = n13Var.C;
                if (kd8Var != null) {
                    kd8Var.a();
                    n13Var.z.removeView(n13Var.C);
                    n13Var.C = null;
                    break;
                }
                break;
            default:
                n13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(k93.h).start();
                break;
        }
    }
}
