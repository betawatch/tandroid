// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                chatActivityEnterView.Y6 = null;
                chatActivityEnterView.Z6 = false;
                if (!chatActivityEnterView.N2) {
                    az1 az1Var = chatActivityEnterView.F0;
                    if (az1Var != null) {
                        az1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    zp3 zp3Var = chatActivityEnterView.j1;
                    if (zp3Var != null) {
                        zp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new yn1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(f73.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                bs8 bs8Var = (bs8) obj;
                bs8Var.I.e();
                bs8Var.b = f;
                if (f <= 0.0f) {
                    bs8Var.H = -1;
                }
                bs8Var.c(true);
                bs8Var.f = false;
                if (bs8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    bs8Var.Q.run();
                    break;
                }
                break;
            case 5:
                y49 y49Var = (y49) obj;
                w1d w1dVar = y49Var.r;
                w1dVar.getClass();
                w1dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!y49Var.S) {
                        ValueAnimator valueAnimator = y49Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(y49Var.R, 1.0f);
                        y49Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        y49Var.Q.setInterpolator(f73.g);
                        y49Var.Q.addUpdateListener(new t49(y49Var, b3));
                        y49Var.Q.start();
                        break;
                    }
                } else {
                    y49Var.b();
                    break;
                }
                break;
            case 6:
                gc9 gc9Var = (gc9) obj;
                gc9Var.G = f;
                gc9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                swa swaVar = (swa) obj;
                swaVar.w = f;
                colorMatrix.setSaturation(f);
                if (eyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - swaVar.w) * (-0.3f));
                }
                swaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                k1d k1dVar = (k1d) obj;
                if (k1dVar.s0 == animator) {
                    k1dVar.s0 = null;
                    k1dVar.T0(f);
                    k1dVar.x0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                bs8 bs8Var = (bs8) this.c;
                bs8Var.f = true;
                bs8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
