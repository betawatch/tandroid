// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class yk extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public yk(z39 z39Var) {
        this.a = (byte) 1;
        this.b = z39Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(pqb.v0(pqb.n6, (kqb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(pqb.v(pqb.p1(0.55f, textPaint.getColor()), pqb.p1(0.4f, ((z39) obj).J)));
                break;
            case 2:
                textPaint.setColor(pqb.v(pqb.p1(0.55f, textPaint.getColor()), pqb.p1(0.4f, pqb.v0(pqb.Fi, ((so9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((trc) obj).t0);
                break;
            default:
                float[] fArr = ((auc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = en2.f(fArr[8], ivc.p(-9577217, 0, fArr), ivc.p(-9577217, 3, fArr));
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
