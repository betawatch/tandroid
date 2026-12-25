// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                y7Var.a0 = null;
                y7Var.a = f;
                y7Var.invalidate();
                break;
            case 1:
                yj0 yj0Var = (yj0) obj;
                yj0Var.g = f;
                yj0Var.invalidateSelf();
                break;
            case 2:
                b11 b11Var = (b11) obj;
                b11Var.i = f;
                b11Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    u02 u02Var = chatActivityEnterView.I0;
                    if (u02Var != null) {
                        u02Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    st3 st3Var = chatActivityEnterView.m1;
                    if (st3Var != null) {
                        st3Var.n();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new pp1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(k93.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                iz8 iz8Var = (iz8) obj;
                iz8Var.L.e();
                iz8Var.b = f;
                if (f <= 0.0f) {
                    iz8Var.K = -1;
                }
                iz8Var.c(true);
                iz8Var.f = false;
                if (iz8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    iz8Var.T.run();
                    break;
                }
                break;
            case 5:
                kc9 kc9Var = (kc9) obj;
                kdd kddVar = kc9Var.r;
                kddVar.getClass();
                kddVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!kc9Var.V) {
                        ValueAnimator valueAnimator = kc9Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(kc9Var.U, 1.0f);
                        kc9Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        kc9Var.T.setInterpolator(k93.g);
                        kc9Var.T.addUpdateListener(new fc9(kc9Var, b3));
                        kc9Var.T.start();
                        break;
                    }
                } else {
                    kc9Var.b();
                    break;
                }
                break;
            case 6:
                yj9 yj9Var = (yj9) obj;
                yj9Var.J = f;
                yj9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                o5b o5bVar = (o5b) obj;
                o5bVar.w = f;
                colorMatrix.setSaturation(f);
                if (d7c.I.o()) {
                    cn.h(colorMatrix, (1.0f - o5bVar.w) * (-0.3f));
                }
                o5bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                ycd ycdVar = (ycd) obj;
                if (ycdVar.v0 == animator) {
                    ycdVar.v0 = null;
                    ycdVar.c1(f);
                    ycdVar.A0.n(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                iz8 iz8Var = (iz8) this.c;
                iz8Var.f = true;
                iz8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
