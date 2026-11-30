// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                au4 au4Var = (au4) obj;
                fu4 fu4Var = au4Var.b;
                ValueAnimator valueAnimator = fu4Var.d0;
                xt4 xt4Var = fu4Var.i0;
                xt4 xt4Var2 = fu4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    fu4Var.d0.cancel();
                    fu4Var.d0 = null;
                }
                AnimatorSet animatorSet = fu4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    fu4Var.e0.cancel();
                    fu4Var.e0 = null;
                }
                if (Math.abs(fu4Var.b.d) <= 10.0f) {
                    gl.r(fu4Var.f0);
                    fu4Var.e0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fu4Var.b.d, f2);
                    ofFloat.addUpdateListener(xt4Var2);
                    ofFloat.setDuration(220L);
                    t43 t43Var = t43.h;
                    ofFloat.setInterpolator(t43Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(xt4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = gl.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fu4Var.b.i, f);
                    ofFloat3.addUpdateListener(xt4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(t43Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(xt4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    fu4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    fu4Var.e0.addListener(new ln2(au4Var, (byte) 23));
                    fu4Var.e0.start();
                    break;
                } else {
                    fu4Var.l();
                    break;
                }
            default:
                l99 l99Var = (l99) ((hv5) obj).b;
                if (l99Var.d1 != null && (view = l99Var.M1) != null) {
                    l99Var.n1(view, f2, f, true);
                    l99Var.d1 = null;
                    break;
                }
                break;
        }
    }
}
