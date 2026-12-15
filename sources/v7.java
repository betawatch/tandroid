// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ds8 ds8Var = (ds8) obj;
                ds8Var.I.e();
                ds8Var.b = f;
                if (f <= 0.0f) {
                    ds8Var.H = -1;
                }
                ds8Var.c(true);
                ds8Var.f = false;
                if (ds8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    ds8Var.Q.run();
                    break;
                }
                break;
            case 5:
                a59 a59Var = (a59) obj;
                y1d y1dVar = a59Var.r;
                y1dVar.getClass();
                y1dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!a59Var.S) {
                        ValueAnimator valueAnimator = a59Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(a59Var.R, 1.0f);
                        a59Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        a59Var.Q.setInterpolator(f73.g);
                        a59Var.Q.addUpdateListener(new v49(a59Var, b3));
                        a59Var.Q.start();
                        break;
                    }
                } else {
                    a59Var.b();
                    break;
                }
                break;
            case 6:
                ic9 ic9Var = (ic9) obj;
                ic9Var.G = f;
                ic9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                uwa uwaVar = (uwa) obj;
                uwaVar.w = f;
                colorMatrix.setSaturation(f);
                if (gyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - uwaVar.w) * (-0.3f));
                }
                uwaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                m1d m1dVar = (m1d) obj;
                if (m1dVar.s0 == animator) {
                    m1dVar.s0 = null;
                    m1dVar.T0(f);
                    m1dVar.x0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                ds8 ds8Var = (ds8) this.c;
                ds8Var.f = true;
                ds8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
