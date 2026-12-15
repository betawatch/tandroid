// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v97 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public v97(w97 w97Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(eyb.v0(null, eyb.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(eyb.N2.getColor());
                break;
            case 2:
                textPaint.setColor(eyb.i2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ v97(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
