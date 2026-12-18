// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                yi0 yi0Var = (yi0) obj;
                yi0Var.g = f;
                yi0Var.invalidateSelf();
                break;
            case 2:
                c01 c01Var = (c01) obj;
                c01Var.i = f;
                c01Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    yz1 yz1Var = chatActivityEnterView.I0;
                    if (yz1Var != null) {
                        yz1Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    ns3 ns3Var = chatActivityEnterView.m1;
                    if (ns3Var != null) {
                        ns3Var.o();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new to1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i83.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                uy8 uy8Var = (uy8) obj;
                uy8Var.L.e();
                uy8Var.b = f;
                if (f <= 0.0f) {
                    uy8Var.K = -1;
                }
                uy8Var.c(true);
                uy8Var.f = false;
                if (uy8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    uy8Var.T.run();
                    break;
                }
                break;
            case 5:
                sb9 sb9Var = (sb9) obj;
                hcd hcdVar = sb9Var.r;
                hcdVar.getClass();
                hcdVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!sb9Var.V) {
                        ValueAnimator valueAnimator = sb9Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sb9Var.U, 1.0f);
                        sb9Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        sb9Var.T.setInterpolator(i83.g);
                        sb9Var.T.addUpdateListener(new nb9(sb9Var, b3));
                        sb9Var.T.start();
                        break;
                    }
                } else {
                    sb9Var.b();
                    break;
                }
                break;
            case 6:
                ej9 ej9Var = (ej9) obj;
                ej9Var.J = f;
                ej9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                q4b q4bVar = (q4b) obj;
                q4bVar.w = f;
                colorMatrix.setSaturation(f);
                if (j6c.I.o()) {
                    cm.h(colorMatrix, (1.0f - q4bVar.w) * (-0.3f));
                }
                q4bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                vbd vbdVar = (vbd) obj;
                if (vbdVar.v0 == animator) {
                    vbdVar.v0 = null;
                    vbdVar.a1(f);
                    vbdVar.A0.o(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                uy8 uy8Var = (uy8) this.c;
                uy8Var.f = true;
                uy8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
