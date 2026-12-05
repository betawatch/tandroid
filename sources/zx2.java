// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;

    public /* synthetic */ zx2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.c0 = null;
                break;
            case 1:
                oy2Var.A.g0(null);
                x38 x38Var = oy2Var.C;
                if (x38Var != null) {
                    x38Var.a();
                    oy2Var.z.removeView(oy2Var.C);
                    oy2Var.C = null;
                    break;
                }
                break;
            default:
                oy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(j63.h).start();
                break;
        }
    }
}
