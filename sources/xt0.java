// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
