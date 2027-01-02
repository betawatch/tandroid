// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yk2 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public yk2(n47 n47Var) {
        this.a = (byte) 2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setAlpha((int) (textPaint.getAlpha() * 0.65f));
                break;
            case 1:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                break;
            case 2:
                textPaint.setTypeface(pm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(eve.v0(null, eve.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 3:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(eve.N2.getColor());
                break;
            case 4:
                textPaint.setColor(eve.i2.linkColor);
                break;
            case 5:
                textPaint.setColor(eve.i2.linkColor);
                break;
            case 6:
                break;
            case 7:
                textPaint.setAlpha((int) (textPaint.getAlpha() * 0.66f));
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ yk2(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
