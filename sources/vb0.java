// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ vb0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (!lc0Var.V) {
                    if (lc0Var.O <= 0.0f) {
                        lc0Var.l0(!lc0Var.a.w, true, false);
                        break;
                    } else {
                        if (lc0Var.N != null) {
                            lc0Var.F = 1.0f;
                            lc0Var.G = true;
                        }
                        ol.u1(lc0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                lc0Var.getClass();
                lc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
