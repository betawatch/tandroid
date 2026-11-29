// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc0 b;

    public /* synthetic */ yb0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                if (!oc0Var.V) {
                    if (oc0Var.O <= 0.0f) {
                        oc0Var.l0(!oc0Var.a.w, true, false);
                        break;
                    } else {
                        if (oc0Var.N != null) {
                            oc0Var.F = 1.0f;
                            oc0Var.G = true;
                        }
                        hm.t1(oc0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                oc0Var.getClass();
                oc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
