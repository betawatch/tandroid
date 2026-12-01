// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class yk extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public yk(j69 j69Var) {
        this.a = (byte) 1;
        this.b = j69Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(etb.v0(etb.n6, (atb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(etb.v(etb.p1(0.55f, textPaint.getColor()), etb.p1(0.4f, ((j69) obj).J)));
                break;
            case 2:
                textPaint.setColor(etb.v(etb.p1(0.55f, textPaint.getColor()), etb.p1(0.4f, etb.v0(etb.Fi, ((er9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((iuc) obj).t0);
                break;
            default:
                float[] fArr = ((pwc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = yn2.f(fArr[8], xxc.p(-9577217, 0, fArr), xxc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ yk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
