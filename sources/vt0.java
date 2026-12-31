// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ vt0(gu0 gu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        gu0 gu0Var = this.b;
        switch (b) {
            case 0:
                gu0Var.l0.setLoading(false);
                gu0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                gu0Var.e0.setLoading(false);
                gu0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
