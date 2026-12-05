// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wfc extends vfc {
    public wfc(String str) {
        super(str.replace((char) 8238, ' '), (cub) null);
    }

    @Override // vfc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pl.o());
        textPaint.setUnderlineText(false);
    }
}
