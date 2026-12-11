// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v7(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                y7 y7Var = (y7) obj;
                y7Var.U = null;
                y7Var.a = f;
                y7Var.invalidate();
                break;
            case 1:
                mi0 mi0Var = (mi0) obj;
                mi0Var.g = f;
                mi0Var.invalidateSelf();
                break;
            case 2:
                oz0 oz0Var = (oz0) obj;
                oz0Var.i = f;
                oz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.a7 = null;
                chatActivityEnterView.b7 = false;
                if (!chatActivityEnterView.N2) {
                    az1 az1Var = chatActivityEnterView.F0;
                    if (az1Var != null) {
                        az1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    kp3 kp3Var = chatActivityEnterView.j1;
                    if (kp3Var != null) {
                        kp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new zn1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(r63.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                xq8 xq8Var = (xq8) obj;
                xq8Var.I.e();
                xq8Var.b = f;
                if (f <= 0.0f) {
                    xq8Var.H = -1;
                }
                xq8Var.c(true);
                xq8Var.f = false;
                if (xq8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xq8Var.Q.run();
                    break;
                }
                break;
            case 5:
                s39 s39Var = (s39) obj;
                tzc tzcVar = s39Var.r;
                tzcVar.getClass();
                tzcVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!s39Var.S) {
                        ValueAnimator valueAnimator = s39Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s39Var.R, 1.0f);
                        s39Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        s39Var.Q.setInterpolator(r63.g);
                        s39Var.Q.addUpdateListener(new n39(s39Var, b3));
                        s39Var.Q.start();
                        break;
                    }
                } else {
                    s39Var.b();
                    break;
                }
                break;
            case 6:
                bb9 bb9Var = (bb9) obj;
                bb9Var.G = f;
                bb9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                gva gvaVar = (gva) obj;
                gvaVar.w = f;
                colorMatrix.setSaturation(f);
                if (jwb.I.o()) {
                    am.h(colorMatrix, (1.0f - gvaVar.w) * (-0.3f));
                }
                gvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                hzc hzcVar = (hzc) obj;
                if (hzcVar.s0 == animator) {
                    hzcVar.s0 = null;
                    hzcVar.T0(f);
                    hzcVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xq8 xq8Var = (xq8) this.c;
                xq8Var.f = true;
                xq8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
