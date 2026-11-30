// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class voc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ voc(Object obj, Object obj2, byte b) {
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
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue;
                view.setTranslationY(gl.M(8.0f) * f);
                view.setAlpha(floatValue);
                view2.setTranslationY((-gl.M(6.0f)) * floatValue);
                view2.setAlpha(f);
                break;
            case 1:
                ppc ppcVar = (ppc) obj2;
                bmc bmcVar = (bmc) obj;
                bmcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bmcVar.c();
                int i = bmcVar.h;
                if (((i >= 0 && i <= 2) || (i >= 180 && i <= 182)) && ppcVar.S) {
                    ppcVar.R.pause();
                    AnimatorSet animatorSet = ppcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 2:
                ((sqc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((r12) obj).invalidate();
                break;
            default:
                zqc zqcVar = (zqc) obj2;
                zqcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zqcVar.c - r0)) + zqcVar.e);
                zqcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zqcVar.d - r0)) + zqcVar.f);
                ((mpc) obj).invalidate();
                break;
        }
    }
}
