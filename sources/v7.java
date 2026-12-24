// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                kz0 kz0Var = (kz0) obj;
                kz0Var.i = f;
                kz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.Y6 = null;
                chatActivityEnterView.Z6 = false;
                if (!chatActivityEnterView.N2) {
                    ty1 ty1Var = chatActivityEnterView.F0;
                    if (ty1Var != null) {
                        ty1Var.setText("");
                        chatActivityEnterView.F0.setAlpha(1.0f);
                    }
                    cq3 cq3Var = chatActivityEnterView.j1;
                    if (cq3Var != null) {
                        cq3Var.o();
                    }
                    chatActivityEnterView.R0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new un1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(a73.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                tt8 tt8Var = (tt8) obj;
                tt8Var.I.e();
                tt8Var.b = f;
                if (f <= 0.0f) {
                    tt8Var.H = -1;
                }
                tt8Var.c(true);
                tt8Var.f = false;
                if (tt8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    tt8Var.Q.run();
                    break;
                }
                break;
            case 5:
                u69 u69Var = (u69) obj;
                f5d f5dVar = u69Var.r;
                f5dVar.getClass();
                f5dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!u69Var.S) {
                        ValueAnimator valueAnimator = u69Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u69Var.R, 1.0f);
                        u69Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        u69Var.Q.setInterpolator(a73.g);
                        u69Var.Q.addUpdateListener(new p69(u69Var, b3));
                        u69Var.Q.start();
                        break;
                    }
                } else {
                    u69Var.b();
                    break;
                }
                break;
            case 6:
                ee9 ee9Var = (ee9) obj;
                ee9Var.G = f;
                ee9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                tya tyaVar = (tya) obj;
                tyaVar.w = f;
                colorMatrix.setSaturation(f);
                if (p0c.I.o()) {
                    bm.h(colorMatrix, (1.0f - tyaVar.w) * (-0.3f));
                }
                tyaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                s4d s4dVar = (s4d) obj;
                if (s4dVar.s0 == animator) {
                    s4dVar.s0 = null;
                    s4dVar.T0(f);
                    s4dVar.x0.o(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                tt8 tt8Var = (tt8) this.c;
                tt8Var.f = true;
                tt8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
