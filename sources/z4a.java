// default package

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x6a b;

    public /* synthetic */ z4a(x6a x6aVar, byte b) {
        this.a = b;
        this.b = x6aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                x6aVar.getClass();
                x6aVar.E(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                r5a r5aVar = x6aVar.b0;
                float floatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x6aVar.setTranslationY((1.0f - floatValue) * ol.M(8.0f));
                View view = x6aVar.n0;
                if (view != null) {
                    view.setAlpha(floatValue);
                }
                h82 h82Var = x6aVar.o0;
                if (h82Var != null) {
                    h82Var.setAlpha(floatValue * floatValue);
                }
                r5aVar.setAlpha(floatValue);
                r5aVar.invalidate();
                x6aVar.invalidate();
                break;
            case 2:
                x6aVar.l();
                break;
            default:
                View view2 = x6aVar.u0;
                if (view2 != null) {
                    view2.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                int v = wtb.v(wtb.v0(wtb.G8, x6aVar.a1), lo2.o(-16777216, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
                View view3 = x6aVar.n0;
                if (view3 != null) {
                    view3.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                }
                h82 h82Var2 = x6aVar.o0;
                if (h82Var2 != null) {
                    h82Var2.getBackground().setColorFilter(new PorterDuffColorFilter(v, PorterDuff.Mode.MULTIPLY));
                    break;
                }
                break;
        }
    }
}
