// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vx1 extends q4b {
    public boolean R0;
    public final /* synthetic */ wx1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(wx1 wx1Var, Activity activity) {
        super(activity);
        this.S0 = wx1Var;
        this.R0 = true;
    }

    @Override // q4b
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cn.M(4.0f) + getTextWidth();
            wx1 wx1Var = this.S0;
            wx1Var.Z2 = M;
            NumberTextView numberTextView = wx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
