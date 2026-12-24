// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;
    public final /* synthetic */ pdb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ zj1(sk1 sk1Var, pdb pdbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = sk1Var;
        this.c = pdbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        pdb pdbVar = this.c;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                sk1Var.A0.setLoading(false);
                pdbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                sk1Var.G0.setLoading(false);
                pdbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                sk1Var.G0.setLoading(false);
                pdbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
