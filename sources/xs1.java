// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xs1 extends tw1 {
    public final /* synthetic */ hw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(hw1 hw1Var, Context context) {
        super(context);
        this.d = hw1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        hw1 hw1Var = this.d;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            ws1Var.invalidate();
        }
        if (getVisibility() != 8) {
            hw1Var.H7(true);
            FrameLayout frameLayout = hw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            hw1Var.O7();
            hw1Var.Q7();
            View view = hw1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i != 8 || (frameLayout = this.d.R) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
