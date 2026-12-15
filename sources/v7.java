// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                as8 as8Var = (as8) obj;
                as8Var.I.e();
                as8Var.b = f;
                if (f <= 0.0f) {
                    as8Var.H = -1;
                }
                as8Var.c(true);
                as8Var.f = false;
                if (as8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    as8Var.Q.run();
                    break;
                }
                break;
            case 5:
                x49 x49Var = (x49) obj;
                u1d u1dVar = x49Var.r;
                u1dVar.getClass();
                u1dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!x49Var.S) {
                        ValueAnimator valueAnimator = x49Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(x49Var.R, 1.0f);
                        x49Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        x49Var.Q.setInterpolator(f73.g);
                        x49Var.Q.addUpdateListener(new s49(x49Var, b3));
                        x49Var.Q.start();
                        break;
                    }
                } else {
                    x49Var.b();
                    break;
                }
                break;
            case 6:
                fc9 fc9Var = (fc9) obj;
                fc9Var.G = f;
                fc9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                rwa rwaVar = (rwa) obj;
                rwaVar.w = f;
                colorMatrix.setSaturation(f);
                if (cyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - rwaVar.w) * (-0.3f));
                }
                rwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                i1d i1dVar = (i1d) obj;
                if (i1dVar.s0 == animator) {
                    i1dVar.s0 = null;
                    i1dVar.T0(f);
                    i1dVar.x0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                as8 as8Var = (as8) this.c;
                as8Var.f = true;
                as8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
