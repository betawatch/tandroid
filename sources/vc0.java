// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld0 b;

    public /* synthetic */ vc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                if (!ld0Var.W) {
                    if (ld0Var.Q <= 0.0f) {
                        ld0Var.u0(!ld0Var.a.w, true, false);
                        break;
                    } else {
                        if (ld0Var.P != null) {
                            ld0Var.I = 1.0f;
                            ld0Var.J = true;
                        }
                        pm.x1(ld0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                ld0Var.getClass();
                ld0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
