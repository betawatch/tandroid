// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vt4(Object obj, float f, float f2, byte b) {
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
                wt4 wt4Var = (wt4) obj;
                bu4 bu4Var = wt4Var.b;
                ValueAnimator valueAnimator = bu4Var.g0;
                tt4 tt4Var = bu4Var.l0;
                tt4 tt4Var2 = bu4Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bu4Var.g0.cancel();
                    bu4Var.g0 = null;
                }
                AnimatorSet animatorSet = bu4Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    bu4Var.h0.cancel();
                    bu4Var.h0 = null;
                }
                if (Math.abs(bu4Var.b.d) <= 10.0f) {
                    pm.r(bu4Var.i0);
                    bu4Var.h0 = new AnimatorSet();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(bu4Var.b.d, f2);
                    ofFloat.addUpdateListener(tt4Var2);
                    ofFloat.setDuration(220L);
                    q33 q33Var = q33.h;
                    ofFloat.setInterpolator(q33Var);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat2.addUpdateListener(tt4Var2);
                    ofFloat2.setStartDelay(220L);
                    ofFloat2.setDuration(600L);
                    OvershootInterpolator overshootInterpolator = pm.H;
                    ofFloat2.setInterpolator(overshootInterpolator);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(bu4Var.b.i, f);
                    ofFloat3.addUpdateListener(tt4Var);
                    ofFloat3.setDuration(220L);
                    ofFloat3.setInterpolator(q33Var);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                    ofFloat4.addUpdateListener(tt4Var);
                    ofFloat4.setStartDelay(220L);
                    ofFloat4.setDuration(600L);
                    ofFloat4.setInterpolator(overshootInterpolator);
                    bu4Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                    bu4Var.h0.addListener(new xe4((Object) wt4Var, (byte) 3));
                    bu4Var.h0.start();
                    break;
                } else {
                    bu4Var.l();
                    break;
                }
            default:
                a89 a89Var = (a89) ((vv5) obj).b;
                if (a89Var.g1 != null && (view = a89Var.P1) != null) {
                    a89Var.s1(view, f2, f, true);
                    a89Var.g1 = null;
                    break;
                }
                break;
        }
    }
}
