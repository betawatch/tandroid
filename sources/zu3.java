// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av3 b;

    public /* synthetic */ zu3(av3 av3Var, byte b) {
        this.a = b;
        this.b = av3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        av3 av3Var = this.b;
        switch (b) {
            case 0:
                if (av3Var.L > 0) {
                    av3Var.dualToggleShape();
                    try {
                        av3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                av3Var.focusToPoint((int) av3Var.J, (int) av3Var.K);
                break;
        }
    }
}
