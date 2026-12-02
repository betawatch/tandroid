// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xj3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ rl3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj3(rl3 rl3Var, Context context, rl3 rl3Var2, byte b) {
        super(context, rl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = rl3Var;
                super(context, rl3Var2, false);
                break;
            default:
                this.Y0 = rl3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        rl3 rl3Var = this.Y0;
        switch (b) {
            case 0:
                rl3Var.L1.j(rl3Var.I1, i == 0, true);
                break;
            default:
                rl3Var.L1.j(rl3Var.K1, i == 0, true);
                break;
        }
    }
}
