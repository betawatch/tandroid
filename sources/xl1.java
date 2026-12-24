// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm1 b;
    public final /* synthetic */ llb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ xl1(pm1 pm1Var, llb llbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = pm1Var;
        this.c = llbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        llb llbVar = this.c;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                pm1Var.D0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                pm1Var.J0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                pm1Var.J0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
