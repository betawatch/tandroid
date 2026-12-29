// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zv4 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public zv4(za7 za7Var) {
        this.a = (byte) 1;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                break;
            case 1:
                textPaint.setTypeface(nm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(yle.v0(null, yle.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(yle.N2.getColor());
                break;
            case 3:
                textPaint.setColor(yle.i2.linkColor);
                break;
            case 4:
                textPaint.setColor(yle.i2.linkColor);
                break;
            case 5:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ zv4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
