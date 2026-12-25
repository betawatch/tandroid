// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zga implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xia b;

    public /* synthetic */ zga(xia xiaVar, byte b) {
        this.a = b;
        this.b = xiaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                xiaVar.getClass();
                xiaVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                rha rhaVar = xiaVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xiaVar.setTranslationY((1.0f - floatValue) * cn.M(8.0f));
                View view = xiaVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                la2 la2Var = xiaVar.r0;
                if (la2Var != null) {
                    la2Var.setAlpha(floatValue * floatValue);
                }
                rhaVar.setAlpha(floatValue);
                rhaVar.invalidate();
                xiaVar.invalidate();
                break;
            case 2:
                xiaVar.k();
                break;
            default:
                View view2 = xiaVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = d7c.s(d7c.u0(d7c.A8, xiaVar.d1), mr2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = xiaVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                la2 la2Var2 = xiaVar.r0;
                if (la2Var2 != null) {
                    la2Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
