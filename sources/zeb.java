// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zeb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zeb(Object obj, Object obj2, byte b) {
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
                afb afbVar = (afb) obj2;
                o95[] o95VarArr = (o95[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < o95VarArr.length; i++) {
                    afbVar.c[i] = (afbVar.d[i] * floatValue) + ((1.0f - floatValue) * afbVar.e[i]);
                }
                afbVar.invalidate();
                break;
            case 1:
                lpb lpbVar = (lpb) obj2;
                lpbVar.getClass();
                ((kpb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lpbVar.i();
                break;
            case 2:
                ((View) ((rcd) ((kx8) obj2).b).d.getParent()).invalidate();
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
                gxc gxcVar = (gxc) obj2;
                stc stcVar = (stc) obj;
                stcVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                stcVar.c();
                int i2 = stcVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && gxcVar.S) {
                    gxcVar.R.pause();
                    AnimatorSet animatorSet = gxcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        break;
                    }
                }
                break;
            case 5:
                ((lyc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ba7) obj).invalidate();
                break;
            default:
                syc sycVar = (syc) obj2;
                sycVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (sycVar.c - r0)) + sycVar.e);
                sycVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (sycVar.d - r0)) + sycVar.f);
                ((dxc) obj).invalidate();
                break;
        }
    }
}
