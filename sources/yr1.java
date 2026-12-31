// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yr1 extends iv1 {
    public final /* synthetic */ wu1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(wu1 wu1Var, Context context) {
        super(context);
        this.d = wu1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        wu1 wu1Var = this.d;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            xr1Var.invalidate();
        }
        if (getVisibility() != 8) {
            wu1Var.P7(true);
            FrameLayout frameLayout = wu1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            wu1Var.W7();
            wu1Var.Y7();
            View view = wu1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i != 8 || (frameLayout = this.d.V) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
