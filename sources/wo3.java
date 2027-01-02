// default package

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wo3 extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ wo3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float A;
        float A2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xo3 xo3Var = (xo3) obj;
                LinearGradient linearGradient = xo3Var.k;
                if (linearGradient != null && xo3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    break;
                }
                break;
            case 1:
                hwf hwfVar = (hwf) obj;
                float f = (jwf.W3 - hwfVar.c) / 360.0f;
                if (f <= 0.0f) {
                    A = hwfVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = hwfVar.d;
                    A = vd4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, (((jwf.W3 - hwfVar.c) / 1500.0f) - 0.2f) / 0.8f));
                float A3 = dja.A(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(im2.f(A3, jwf.X3, jwf.Y3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = jwf.Z3;
                if (f3 > 0.0f && A3 < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, eve.q1((1.0f - A3) * 0.55f * A, jwf.X3));
                    break;
                }
                break;
            default:
                vwf vwfVar = (vwf) obj;
                float f4 = (wwf.h2 - vwfVar.c) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = vwfVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = vwfVar.d;
                    A2 = vd4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = wwf.b((((wwf.h2 - vwfVar.c) / 1900.0f) - 0.2f) / 0.8f);
                float A4 = dja.A(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(im2.f(A4, wwf.d2, wwf.e2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (A4 < 1.0f) {
                    textPaint.setShadowLayer(wwf.f2, 0.0f, 0.0f, eve.q1((1.0f - A4) * 0.55f * A2, wwf.d2));
                    break;
                }
                break;
        }
    }
}
