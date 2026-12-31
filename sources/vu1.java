// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vu1 extends kpa {
    public boolean R0;
    public final /* synthetic */ wu1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu1(wu1 wu1Var, Activity activity) {
        super(activity);
        this.S0 = wu1Var;
        this.R0 = true;
    }

    @Override // kpa
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = pm.M(4.0f) + getTextWidth();
            wu1 wu1Var = this.S0;
            wu1Var.Z2 = M;
            NumberTextView numberTextView = wu1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
