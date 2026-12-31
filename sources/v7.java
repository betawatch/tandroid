// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        byte b2 = 1;
        byte b3 = 2;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                y7 y7Var = (y7) obj;
                y7Var.a0 = null;
                y7Var.a = f;
                y7Var.invalidate();
                break;
            case 1:
                wi0 wi0Var = (wi0) obj;
                wi0Var.g = f;
                wi0Var.invalidateSelf();
                break;
            case 2:
                lz0 lz0Var = (lz0) obj;
                lz0Var.i = f;
                lz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    ux1 ux1Var = chatActivityEnterView.I0;
                    if (ux1Var != null) {
                        ux1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    xo3 xo3Var = chatActivityEnterView.m1;
                    if (xo3Var != null) {
                        xo3Var.n();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new gn1(this, f, b3));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                no8 no8Var = (no8) obj;
                no8Var.L.e();
                no8Var.b = f;
                if (f <= 0.0f) {
                    no8Var.K = -1;
                }
                no8Var.c(true);
                no8Var.f = false;
                if (no8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    no8Var.T.run();
                    break;
                }
                break;
            case 5:
                u09 u09Var = (u09) obj;
                i0g i0gVar = u09Var.r;
                i0gVar.getClass();
                i0gVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!u09Var.V) {
                        ValueAnimator valueAnimator = u09Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u09Var.U, 1.0f);
                        u09Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        u09Var.T.setInterpolator(t43.g);
                        u09Var.T.addUpdateListener(new p09(u09Var, b2));
                        u09Var.T.start();
                        break;
                    }
                } else {
                    u09Var.b();
                    break;
                }
                break;
            case 6:
                d89 d89Var = (d89) obj;
                d89Var.J = f;
                d89Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                hqa hqaVar = (hqa) obj;
                hqaVar.w = f;
                colorMatrix.setSaturation(f);
                if (ave.I.o()) {
                    pm.h(colorMatrix, (1.0f - hqaVar.w) * (-0.3f));
                }
                hqaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                wzf wzfVar = (wzf) obj;
                if (wzfVar.v0 == animator) {
                    wzfVar.v0 = null;
                    wzfVar.c1(f);
                    wzfVar.A0.l(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                no8 no8Var = (no8) this.c;
                no8Var.f = true;
                no8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
