// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xx1 extends p5b {
    public boolean R0;
    public final /* synthetic */ yx1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx1(yx1 yx1Var, Activity activity) {
        super(activity);
        this.S0 = yx1Var;
        this.R0 = true;
    }

    @Override // p5b
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cn.M(4.0f) + getTextWidth();
            yx1 yx1Var = this.S0;
            yx1Var.Z2 = M;
            NumberTextView numberTextView = yx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
