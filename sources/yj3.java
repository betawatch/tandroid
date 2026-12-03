// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yj3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ sl3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj3(sl3 sl3Var, Context context, sl3 sl3Var2, byte b) {
        super(context, sl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = sl3Var;
                super(context, sl3Var2, false);
                break;
            default:
                this.Y0 = sl3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        sl3 sl3Var = this.Y0;
        switch (b) {
            case 0:
                sl3Var.L1.j(sl3Var.I1, i == 0, true);
                break;
            default:
                sl3Var.L1.j(sl3Var.K1, i == 0, true);
                break;
        }
    }
}
