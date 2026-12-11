// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;
    public final /* synthetic */ cab c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ zj1(sk1 sk1Var, cab cabVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = sk1Var;
        this.c = cabVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        cab cabVar = this.c;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                sk1Var.A0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                sk1Var.G0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                sk1Var.G0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
