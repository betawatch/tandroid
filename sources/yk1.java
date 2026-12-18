// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl1 b;
    public final /* synthetic */ njb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ yk1(rl1 rl1Var, njb njbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = rl1Var;
        this.c = njbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        njb njbVar = this.c;
        rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                rl1Var.D0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                rl1Var.J0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                rl1Var.J0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
