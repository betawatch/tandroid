// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yv1 extends xxa {
    public boolean O0;
    public final /* synthetic */ zv1 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.P0 = zv1Var;
        this.O0 = true;
    }

    @Override // xxa
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            zv1 zv1Var = this.P0;
            zv1Var.W2 = M;
            NumberTextView numberTextView = zv1Var.V2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
