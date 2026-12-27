// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                vj0 vj0Var = (vj0) obj;
                vj0Var.g = f;
                vj0Var.invalidateSelf();
                break;
            case 2:
                w01 w01Var = (w01) obj;
                w01Var.i = f;
                w01Var.b.invalidate();
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                chatActivityEnterView.b7 = null;
                chatActivityEnterView.c7 = false;
                if (!chatActivityEnterView.Q2) {
                    o02 o02Var = chatActivityEnterView.I0;
                    if (o02Var != null) {
                        o02Var.setText("");
                        chatActivityEnterView.I0.setAlpha(1.0f);
                    }
                    mt3 mt3Var = chatActivityEnterView.m1;
                    if (mt3Var != null) {
                        mt3Var.o();
                    }
                    chatActivityEnterView.U0.invalidate();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new kp1(this, f, b2));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(c93.g);
                    ofFloat.start();
                    break;
                }
                break;
            case 4:
                dz8 dz8Var = (dz8) obj;
                dz8Var.L.e();
                dz8Var.b = f;
                if (f <= 0.0f) {
                    dz8Var.K = -1;
                }
                dz8Var.c(true);
                dz8Var.f = false;
                if (dz8Var.T != null && Math.abs(f - 1.0f) < 0.01f) {
                    dz8Var.T.run();
                    break;
                }
                break;
            case 5:
                gc9 gc9Var = (gc9) obj;
                nwe nweVar = gc9Var.r;
                nweVar.getClass();
                nweVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!gc9Var.V) {
                        ValueAnimator valueAnimator = gc9Var.T;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gc9Var.U, 1.0f);
                        gc9Var.T = ofFloat2;
                        ofFloat2.setDuration(320L);
                        gc9Var.T.setInterpolator(c93.g);
                        gc9Var.T.addUpdateListener(new bc9(gc9Var, b3));
                        gc9Var.T.start();
                        break;
                    }
                } else {
                    gc9Var.b();
                    break;
                }
                break;
            case 6:
                tj9 tj9Var = (tj9) obj;
                tj9Var.J = f;
                tj9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                h5b h5bVar = (h5b) obj;
                h5bVar.w = f;
                colorMatrix.setSaturation(f);
                if (fqd.I.o()) {
                    an.h(colorMatrix, (1.0f - h5bVar.w) * (-0.3f));
                }
                h5bVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                bwe bweVar = (bwe) obj;
                if (bweVar.v0 == animator) {
                    bweVar.v0 = null;
                    bweVar.c1(f);
                    bweVar.A0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                dz8 dz8Var = (dz8) this.c;
                dz8Var.f = true;
                dz8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
