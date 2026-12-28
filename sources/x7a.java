// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9a b;

    public /* synthetic */ x7a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.getClass();
                v9aVar.D(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                q8a q8aVar = v9aVar.e0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.setTranslationY((1.0f - floatValue) * nm.M(8.0f));
                View view = v9aVar.q0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                g82 g82Var = v9aVar.r0;
                if (g82Var != null) {
                    g82Var.setAlpha(floatValue * floatValue);
                }
                q8aVar.setAlpha(floatValue);
                q8aVar.invalidate();
                v9aVar.invalidate();
                break;
            case 2:
                v9aVar.k();
                break;
            default:
                View view2 = v9aVar.x0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int s = aje.s(aje.u0(aje.A8, v9aVar.d1), ro2.p(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = v9aVar.q0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                }
                g82 g82Var2 = v9aVar.r0;
                if (g82Var2 != null) {
                    g82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(s, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
