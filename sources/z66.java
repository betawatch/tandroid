// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z66 implements ed, kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;

    public /* synthetic */ z66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        o76 o76Var = this.b;
        o76Var.j1.getOnItemClickListener().c(i, view);
        if (o76Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                o76Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                o76Var.dismiss();
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                o76Var.U0();
                break;
        }
    }
}
