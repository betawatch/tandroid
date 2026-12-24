// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zkc extends clc {
    public static boolean h = true;
    public final int e;
    public final gzb f;

    public zkc(String str, int i, gzb gzbVar) {
        super(str, (gzb) null);
        this.e = i;
        this.f = gzbVar;
    }

    @Override // clc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(p0c.v0(null, z ? p0c.Sc : p0c.Qc, false));
            } else {
                textPaint.setColor(p0c.v0(null, z ? p0c.Rc : p0c.Pc, false));
            }
        }
        gzb gzbVar = this.f;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
