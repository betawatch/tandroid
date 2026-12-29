// default package

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vr3 extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ vr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float z;
        float z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wr3 wr3Var = (wr3) obj;
                LinearGradient linearGradient = wr3Var.k;
                if (linearGradient != null && wr3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    break;
                }
                break;
            case 1:
                gof gofVar = (gof) obj;
                float f = (iof.W3 - gofVar.c) / 360.0f;
                if (f <= 0.0f) {
                    z = gofVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = gofVar.d;
                    z = sh4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, (((iof.W3 - gofVar.c) / 1500.0f) - 0.2f) / 0.8f));
                float B = mob.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(so2.f(B, iof.X3, iof.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = iof.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, yle.q1((1.0f - B) * 0.55f * z, iof.X3));
                    break;
                }
                break;
            default:
                uof uofVar = (uof) obj;
                float f4 = (vof.h2 - uofVar.c) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = uofVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = uofVar.d;
                    z2 = sh4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = vof.b((((vof.h2 - uofVar.c) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = mob.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(so2.f(B2, vof.d2, vof.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(vof.f2, 0.0f, 0.0f, yle.q1((1.0f - B2) * 0.55f * z2, vof.d2));
                    break;
                }
                break;
        }
    }
}
