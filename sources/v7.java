// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                c11 c11Var = (c11) obj;
                c11Var.i = f;
                c11Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    w02 w02Var = chatActivityEnterView.I0;
                    if (w02Var != null) {
                        w02Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    ut3 ut3Var = chatActivityEnterView.m1;
                    if (ut3Var != null) {
                        ut3Var.n();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new rp1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(m93.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                h09 h09Var = (h09) obj;
                h09Var.L.e();
                h09Var.b = f;
                if (f <= 0.0f) {
                    h09Var.K = -1;
                }
                h09Var.c(true);
                h09Var.f = false;
                if (h09Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    h09Var.T.run();
                    break;
                }
                break;
            case 5:
                kd9 kd9Var = (kd9) obj;
                ved vedVar = kd9Var.r;
                vedVar.getClass();
                vedVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!kd9Var.V) {
                        ValueAnimator valueAnimator = kd9Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(kd9Var.U, 1.0f);
                        kd9Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        kd9Var.T.setInterpolator(m93.g);
                        kd9Var.T.addUpdateListener(new fd9(kd9Var, b3));
                        kd9Var.T.start();
                        break;
                    }
                } else {
                    kd9Var.b();
                    break;
                }
                break;
            case 6:
                zk9 zk9Var = (zk9) obj;
                zk9Var.J = f;
                zk9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                n6b n6bVar = (n6b) obj;
                n6bVar.w = f;
                colorMatrix.setSaturation(f);
                if (l8c.I.o()) {
                    cn.h(colorMatrix, (1.0f - n6bVar.w) * (-0.3f));
                }
                n6bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                ied iedVar = (ied) obj;
                if (iedVar.v0 == animator) {
                    iedVar.v0 = null;
                    iedVar.a1(f);
                    iedVar.A0.n(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                h09 h09Var = (h09) this.c;
                h09Var.f = true;
                h09Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
