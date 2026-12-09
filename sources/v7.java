// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                li0 li0Var = (li0) obj;
                li0Var.g = f;
                li0Var.invalidateSelf();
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
                    ez1 ez1Var = chatActivityEnterView.F0;
                    if (ez1Var != null) {
                        ez1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    lp3 lp3Var = chatActivityEnterView.j1;
                    if (lp3Var != null) {
                        lp3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new co1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t63.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                hr8 hr8Var = (hr8) obj;
                hr8Var.I.e();
                hr8Var.b = f;
                if (f <= 0.0f) {
                    hr8Var.H = -1;
                }
                hr8Var.c(true);
                hr8Var.f = false;
                if (hr8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    hr8Var.Q.run();
                    break;
                }
                break;
            case 5:
                d49 d49Var = (d49) obj;
                b0d b0dVar = d49Var.r;
                b0dVar.getClass();
                b0dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!d49Var.S) {
                        ValueAnimator valueAnimator = d49Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(d49Var.R, 1.0f);
                        d49Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        d49Var.Q.setInterpolator(t63.g);
                        d49Var.Q.addUpdateListener(new y39(d49Var, b3));
                        d49Var.Q.start();
                        break;
                    }
                } else {
                    d49Var.b();
                    break;
                }
                break;
            case 6:
                kb9 kb9Var = (kb9) obj;
                kb9Var.G = f;
                kb9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                mva mvaVar = (mva) obj;
                mvaVar.w = f;
                colorMatrix.setSaturation(f);
                if (nwb.I.o()) {
                    bm.h(colorMatrix, (1.0f - mvaVar.w) * (-0.3f));
                }
                mvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                ozc ozcVar = (ozc) obj;
                if (ozcVar.s0 == animator) {
                    ozcVar.s0 = null;
                    ozcVar.S0(f);
                    ozcVar.x0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                hr8 hr8Var = (hr8) this.c;
                hr8Var.f = true;
                hr8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
