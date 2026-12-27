// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xz4 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public xz4(dg7 dg7Var) {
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
                textPaint.setColor(fqd.v0(null, fqd.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(fqd.N2.getColor());
                break;
            case 3:
                textPaint.setColor(fqd.i2.linkColor);
                break;
            case 4:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ xz4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
