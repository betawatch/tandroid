// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y77 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public y77(z77 z77Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(pl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(lvb.w0(null, lvb.n6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(lvb.T2.getColor());
                break;
            case 2:
                textPaint.setColor(lvb.o2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ y77(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
