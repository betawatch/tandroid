// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v76 implements nd, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;

    public /* synthetic */ v76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        k86 k86Var = this.b;
        k86Var.j1.getOnItemClickListener().c(i, view);
        if (k86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                k86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                k86Var.dismiss();
                qdVar.dismiss();
                break;
            default:
                qdVar.dismiss();
                k86Var.U0();
                break;
        }
    }
}
