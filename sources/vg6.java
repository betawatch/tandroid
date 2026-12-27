// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg6 implements ve, eo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ vg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        kh6 kh6Var = this.b;
        kh6Var.m1.getOnItemClickListener().e(i, view);
        if (kh6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                kh6Var.dismiss();
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                kh6Var.V0();
                break;
        }
    }
}
