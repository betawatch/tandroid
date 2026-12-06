// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk1 b;
    public final /* synthetic */ l9b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ xj1(pk1 pk1Var, l9b l9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = pk1Var;
        this.c = l9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        l9b l9bVar = this.c;
        pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                pk1Var.A0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                pk1Var.G0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                pk1Var.G0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
