// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj3 b;

    public /* synthetic */ yi3(kj3 kj3Var, byte b) {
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
                in5 in5Var = kj3Var.K;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                kj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                kj3Var.c();
                break;
        }
    }
}
