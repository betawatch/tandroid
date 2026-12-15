// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xs1 extends tw1 {
    public final /* synthetic */ gw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        gw1 gw1Var = this.d;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            ws1Var.invalidate();
        }
        if (getVisibility() != 8) {
            gw1Var.D7(true);
            FrameLayout frameLayout = gw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            gw1Var.K7();
            gw1Var.M7();
            View view = gw1Var.fragmentView;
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
