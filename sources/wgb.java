// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wgb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xgb xgbVar = (xgb) obj2;
                x95[] x95VarArr = (x95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < x95VarArr.length; i++) {
                    xgbVar.c[i] = (xgbVar.d[i] * floatValue) + ((1.0f - floatValue) * xgbVar.e[i]);
                }
                xgbVar.invalidate();
                break;
            case 1:
                xrb xrbVar = (xrb) obj2;
                xrbVar.getClass();
                ((wrb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xrbVar.i();
                break;
            case 2:
                ((View) ((fgd) ((dgd) obj2).b).d.getParent()).invalidate();
                break;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(bm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-bm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                break;
            case 4:
                s0d s0dVar = (s0d) obj2;
                dxc dxcVar = (dxc) obj;
                dxcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dxcVar.c();
                int i2 = dxcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && s0dVar.S) {
                    s0dVar.R.pause();
                    AnimatorSet animatorSet = s0dVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((w1d) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((gb7) obj).invalidate();
                break;
            default:
                d2d d2dVar = (d2d) obj2;
                d2dVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (d2dVar.c - r0)) + d2dVar.e);
                d2dVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (d2dVar.d - r0)) + d2dVar.f);
                ((p0d) obj).invalidate();
                break;
        }
    }
}
