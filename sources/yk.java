// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class yk extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public yk(h69 h69Var) {
        this.a = (byte) 1;
        this.b = h69Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ctb.v0(ctb.n6, (ysb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(ctb.v(ctb.p1(0.55f, textPaint.getColor()), ctb.p1(0.4f, ((h69) obj).J)));
                break;
            case 2:
                textPaint.setColor(ctb.v(ctb.p1(0.55f, textPaint.getColor()), ctb.p1(0.4f, ctb.v0(ctb.Fi, ((dr9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((guc) obj).t0);
                break;
            default:
                float[] fArr = ((owc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = yn2.f(fArr[8], wxc.p(-9577217, 0, fArr), wxc.p(-9577217, 3, fArr));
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
