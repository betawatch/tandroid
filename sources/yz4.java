// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yz4 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public yz4(rg7 rg7Var) {
        this.a = (byte) 1;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                break;
            case 1:
                textPaint.setTypeface(an.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ord.v0(null, ord.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(ord.N2.getColor());
                break;
            case 3:
                textPaint.setColor(ord.i2.linkColor);
                break;
            case 4:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ yz4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
