// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yw1 extends t3b {
    public boolean R0;
    public final /* synthetic */ zw1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw1(zw1 zw1Var, Activity activity) {
        super(activity);
        this.S0 = zw1Var;
        this.R0 = true;
    }

    @Override // t3b
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cm.M(4.0f) + getTextWidth();
            zw1 zw1Var = this.S0;
            zw1Var.Y2 = M;
            NumberTextView numberTextView = zw1Var.X2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
