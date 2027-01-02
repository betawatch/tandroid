// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ yb5(View view, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = view;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        View view = this.f;
        switch (b) {
            case 0:
                zb5 zb5Var = (zb5) view;
                zb5Var.P = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                zb5Var.Q = im2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                zb5Var.J.setColorFilter(new PorterDuffColorFilter(zb5Var.P, PorterDuff.Mode.MULTIPLY));
                zb5Var.I.setColor(zb5Var.P);
                zb5Var.r.setColor(zb5Var.Q);
                zb5Var.N.d(im2.p(zb5Var.Q, 38));
                zb5Var.invalidate();
                break;
            case 1:
                uc5 uc5Var = (uc5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc5Var.E0 = im2.f(floatValue, i4, i3);
                int f = im2.f(floatValue, i2, i);
                uc5Var.G0 = f;
                uc5Var.W.setColor(f);
                if (uc5Var.V > 0.0f) {
                    uc5Var.invalidate();
                    break;
                }
                break;
            default:
                cya cyaVar = (cya) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cyaVar.r = im2.f(floatValue2, i4, i3);
                cyaVar.s = im2.f(floatValue2, i2, i);
                cyaVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{cyaVar.r, cyaVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                cyaVar.invalidate();
                break;
        }
    }
}
