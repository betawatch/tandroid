// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class veb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ veb(Object obj, Object obj2, byte b) {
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
                web webVar = (web) obj2;
                m95[] m95VarArr = (m95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < m95VarArr.length; i++) {
                    webVar.c[i] = (webVar.d[i] * floatValue) + ((1.0f - floatValue) * webVar.e[i]);
                }
                webVar.invalidate();
                break;
            case 1:
                epb epbVar = (epb) obj2;
                epbVar.getClass();
                ((dpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epbVar.i();
                break;
            case 2:
                ((View) ((icd) ((hx8) obj2).b).d.getParent()).invalidate();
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
                ywc ywcVar = (ywc) obj2;
                ktc ktcVar = (ktc) obj;
                ktcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ktcVar.c();
                int i2 = ktcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && ywcVar.S) {
                    ywcVar.R.pause();
                    AnimatorSet animatorSet = ywcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((cyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((y97) obj).invalidate();
                break;
            default:
                jyc jycVar = (jyc) obj2;
                jycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jycVar.c - r0)) + jycVar.e);
                jycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (jycVar.d - r0)) + jycVar.f);
                ((vwc) obj).invalidate();
                break;
        }
    }
}
