// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xv1 extends bwa {
    public boolean R0;
    public final /* synthetic */ yv1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(yv1 yv1Var, Activity activity) {
        super(activity);
        this.S0 = yv1Var;
        this.R0 = true;
    }

    @Override // bwa
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = nm.M(4.0f) + getTextWidth();
            yv1 yv1Var = this.S0;
            yv1Var.Z2 = M;
            NumberTextView numberTextView = yv1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
