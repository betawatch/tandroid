// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ xt0(ju0 ju0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = ju0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                ju0Var.i0.setLoading(false);
                ju0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                ju0Var.b0.setLoading(false);
                ju0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
