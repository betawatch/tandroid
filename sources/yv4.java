// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yv4 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public yv4(t97 t97Var) {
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
                textPaint.setColor(aje.v0(null, aje.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(aje.N2.getColor());
                break;
            case 3:
                textPaint.setColor(aje.i2.linkColor);
                break;
            case 4:
                textPaint.setColor(aje.i2.linkColor);
                break;
            case 5:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ yv4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
