// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yac extends xac {
    public yac(String str) {
        super(str.replace((char) 8238, ' '), (hpb) null);
    }

    @Override // xac, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(gl.o());
        textPaint.setUnderlineText(false);
    }
}
