// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements ed, b99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o56 b;

    public /* synthetic */ z46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        o56 o56Var = this.b;
        o56Var.n1.getOnItemClickListener().e(i, view);
        if (o56Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                o56Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                o56Var.dismiss();
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                o56Var.a1();
                break;
        }
    }
}
