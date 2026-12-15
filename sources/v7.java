// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                    xp3 xp3Var = chatActivityEnterView.j1;
                    if (xp3Var != null) {
                        xp3Var.o();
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
                xr8 xr8Var = (xr8) obj;
                xr8Var.I.e();
                xr8Var.b = f;
                if (f <= 0.0f) {
                    xr8Var.H = -1;
                }
                xr8Var.c(true);
                xr8Var.f = false;
                if (xr8Var.Q != null && Math.abs(f - 1.0f) < 0.01f) {
                    xr8Var.Q.run();
                    break;
                }
                break;
            case 5:
                u49 u49Var = (u49) obj;
                l1d l1dVar = u49Var.r;
                l1dVar.getClass();
                l1dVar.setLayerType(0, null);
                if (f != 0.0f) {
                    if (!u49Var.S) {
                        ValueAnimator valueAnimator = u49Var.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u49Var.R, 1.0f);
                        u49Var.Q = ofFloat2;
                        ofFloat2.setDuration(320L);
                        u49Var.Q.setInterpolator(f73.g);
                        u49Var.Q.addUpdateListener(new p49(u49Var, b3));
                        u49Var.Q.start();
                        break;
                    }
                } else {
                    u49Var.b();
                    break;
                }
                break;
            case 6:
                cc9 cc9Var = (cc9) obj;
                cc9Var.G = f;
                cc9Var.invalidate();
                break;
            case 7:
                ColorMatrix colorMatrix = new ColorMatrix();
                owa owaVar = (owa) obj;
                owaVar.w = f;
                colorMatrix.setSaturation(f);
                if (vxb.I.o()) {
                    bm.h(colorMatrix, (1.0f - owaVar.w) * (-0.3f));
                }
                owaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            default:
                z0d z0dVar = (z0d) obj;
                if (z0dVar.s0 == animator) {
                    z0dVar.s0 = null;
                    z0dVar.T0(f);
                    z0dVar.x0.m(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                xr8 xr8Var = (xr8) this.c;
                xr8Var.f = true;
                xr8Var.c = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
