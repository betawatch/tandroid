// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa6 implements re, sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb6 b;

    public /* synthetic */ xa6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        kb6 kb6Var = this.b;
        kb6Var.m1.getOnItemClickListener().f(i, view);
        if (kb6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                kb6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                kb6Var.dismiss();
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                kb6Var.V0();
                break;
        }
    }
}
