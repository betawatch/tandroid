// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy3 b;

    public /* synthetic */ vy3(wy3 wy3Var, byte b) {
        this.a = b;
        this.b = wy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy3 wy3Var = this.b;
        switch (b) {
            case 0:
                if (wy3Var.O > 0) {
                    wy3Var.dualToggleShape();
                    try {
                        wy3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                wy3Var.focusToPoint((int) wy3Var.M, (int) wy3Var.N);
                break;
        }
    }
}
