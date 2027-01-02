// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                vi0 vi0Var = (vi0) obj;
                vi0Var.g = f;
                vi0Var.invalidateSelf();
                break;
            case 2:
                gz0 gz0Var = (gz0) obj;
                gz0Var.i = f;
                gz0Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    hx1 hx1Var = chatActivityEnterView.I0;
                    if (hx1Var != null) {
                        hx1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    on3 on3Var = chatActivityEnterView.m1;
                    if (on3Var != null) {
                        on3Var.n();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new zm1(this, f, b3));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(q33.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                ol8 ol8Var = (ol8) obj;
                ol8Var.L.e();
                ol8Var.b = f;
                if (f <= 0.0f) {
                    ol8Var.K = -1;
                }
                ol8Var.c(true);
                ol8Var.f = false;
                if (ol8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    ol8Var.T.run();
                    break;
                }
                break;
            case 5:
                lx8 lx8Var = (lx8) obj;
                e0g e0gVar = lx8Var.r;
                e0gVar.getClass();
                e0gVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!lx8Var.V) {
                        ValueAnimator valueAnimator = lx8Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(lx8Var.U, 1.0f);
                        lx8Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        lx8Var.T.setInterpolator(q33.g);
                        lx8Var.T.addUpdateListener(new gx8(lx8Var, b2));
                        lx8Var.T.start();
                        break;
                    }
                } else {
                    lx8Var.b();
                    break;
                }
                break;
            case 6:
                p49 p49Var = (p49) obj;
                p49Var.J = f;
                p49Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                lla llaVar = (lla) obj;
                llaVar.w = f;
                colorMatrix.setSaturation(f);
                if (eve.I.o()) {
                    pm.h(colorMatrix, (1.0f - llaVar.w) * (-0.3f));
                }
                llaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                szf szfVar = (szf) obj;
                if (szfVar.v0 == animator) {
                    szfVar.v0 = null;
                    szfVar.c1(f);
                    szfVar.A0.n(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                ol8 ol8Var = (ol8) this.c;
                ol8Var.f = true;
                ol8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
