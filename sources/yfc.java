// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yfc extends vfc {
    public final int e;
    public final cub f;

    public yfc(String str, int i, cub cubVar) {
        super(str, (cub) null);
        this.e = i;
        this.f = cubVar;
    }

    @Override // vfc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(lvb.w0(null, lvb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(lvb.w0(null, lvb.Yc, false));
        } else {
            textPaint.setColor(lvb.w0(null, lvb.Xc, false));
        }
        cub cubVar = this.f;
        if (cubVar != null) {
            cubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
