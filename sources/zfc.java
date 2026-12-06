// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zfc extends cgc {
    public static boolean h = true;
    public final int e;
    public final jub f;

    public zfc(String str, int i, jub jubVar) {
        super(str, (jub) null);
        this.e = i;
        this.f = jubVar;
    }

    @Override // cgc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(svb.x0(null, z ? svb.Yc : svb.Wc, false));
            } else {
                textPaint.setColor(svb.x0(null, z ? svb.Xc : svb.Vc, false));
            }
        }
        jub jubVar = this.f;
        if (jubVar != null) {
            jubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
