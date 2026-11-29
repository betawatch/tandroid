// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yv1 extends yoa {
    public boolean N0;
    public final /* synthetic */ zv1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.O0 = zv1Var;
        this.N0 = true;
    }

    @Override // yoa
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int L = hm.L(4.0f) + getTextWidth();
            zv1 zv1Var = this.O0;
            zv1Var.V2 = L;
            NumberTextView numberTextView = zv1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(L);
            }
        }
    }
}
