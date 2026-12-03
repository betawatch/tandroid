// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zoc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zoc(View view, View view2) {
        this.a = (byte) 1;
        this.b = view;
        this.c = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((View) ((h8d) ((xc9) obj2).b).d.getParent()).invalidate();
                break;
            case 1:
                View view = (View) obj;
                View view2 = (View) obj2;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(ol.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-ol.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 2:
                ysc yscVar = (ysc) obj2;
                lpc lpcVar = (lpc) obj;
                lpcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lpcVar.c();
                int i = lpcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && yscVar.S) {
                    yscVar.R.pause();
                    AnimatorSet animatorSet = yscVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 3:
                ((buc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((t77) obj).invalidate();
                break;
            default:
                iuc iucVar = (iuc) obj2;
                iucVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (iucVar.c - r0)) + iucVar.e);
                iucVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (iucVar.d - r0)) + iucVar.f);
                ((vsc) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ zoc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
