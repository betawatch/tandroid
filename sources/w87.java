// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w87 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public w87(x87 x87Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(am.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(jwb.x0(null, jwb.n6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(jwb.T2.getColor());
                break;
            case 2:
                textPaint.setColor(jwb.o2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ w87(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
