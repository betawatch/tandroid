// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm1 b;
    public final /* synthetic */ mkb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ vl1(nm1 nm1Var, mkb mkbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = nm1Var;
        this.c = mkbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        mkb mkbVar = this.c;
        nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                nm1Var.D0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                nm1Var.J0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                nm1Var.J0.setLoading(false);
                mkbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
