// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zl(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                gm gmVar = (gm) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmVar.lastDrawnCy = gl.S1(f4, f3, floatValue);
                gmVar.lastDrawnCx = gl.S1(f2, f, floatValue);
                break;
            case 1:
                il1 il1Var = (il1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il1Var.k = nf4.A(f3, f4, floatValue2, f4);
                il1Var.l = nf4.A(f, f2, floatValue2, f2);
                il1Var.a.a(f3, f, false);
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.X7;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float A = nf4.A(f3, f4, floatValue3, f4);
                ada adaVar = chatActivityEnterView.q0;
                if (adaVar != null) {
                    adaVar.setAlpha(((f - f2) * floatValue3) + f2);
                    chatActivityEnterView.q0.setTranslationX(A);
                }
                chatActivityEnterView.R0.setTranslationX(A);
                chatActivityEnterView.H = A;
                chatActivityEnterView.C2();
                break;
            case 3:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu4 wu4Var = ((dn3) ((cn3) obj).b).a;
                wu4Var.d = nf4.A(f3, f4, floatValue4, f4);
                wu4Var.i = nf4.A(f, f2, floatValue4, f2);
                break;
            default:
                kc1 kc1Var = (kc1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt9 jt9Var = kc1Var.a;
                jt9Var.setScaleX(gl.S1(f4, f3, floatValue5));
                jt9Var.setScaleY(gl.S1(f4, f3, floatValue5));
                jt9Var.setTranslationX(f2 * floatValue5);
                jt9Var.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                jt9Var.setAlpha(f5);
                kc1Var.s = f5;
                kc1Var.invalidate();
                break;
        }
    }
}
