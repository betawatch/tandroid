// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu3 b;

    public /* synthetic */ xu3(yu3 yu3Var, byte b) {
        this.a = b;
        this.b = yu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu3 yu3Var = this.b;
        switch (b) {
            case 0:
                if (yu3Var.L > 0) {
                    yu3Var.dualToggleShape();
                    try {
                        yu3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                yu3Var.focusToPoint((int) yu3Var.J, (int) yu3Var.K);
                break;
        }
    }
}
