// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj3 b;

    public /* synthetic */ zi3(kj3 kj3Var, byte b) {
        this.a = b;
        this.b = kj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj3 kj3Var = this.b;
        switch (b) {
            case 0:
                kj3Var.p(true, false);
                break;
            case 1:
                sm5 sm5Var = kj3Var.K;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                kj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                kj3Var.c();
                break;
        }
    }
}
