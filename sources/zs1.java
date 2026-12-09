// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zs1 extends ww1 {
    public final /* synthetic */ kw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs1(kw1 kw1Var, Context context) {
        super(context);
        this.d = kw1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kw1 kw1Var = this.d;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            ys1Var.invalidate();
        }
        if (getVisibility() != 8) {
            kw1Var.G7(true);
            FrameLayout frameLayout = kw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            kw1Var.N7();
            kw1Var.P7();
            View view = kw1Var.fragmentView;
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
