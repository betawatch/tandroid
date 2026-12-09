// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zgc extends wgc {
    public final int e;
    public final fvb f;

    public zgc(String str, int i, fvb fvbVar) {
        super(str, (fvb) null);
        this.e = i;
        this.f = fvbVar;
    }

    @Override // wgc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(nwb.x0(null, nwb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(nwb.x0(null, nwb.Yc, false));
        } else {
            textPaint.setColor(nwb.x0(null, nwb.Xc, false));
        }
        fvb fvbVar = this.f;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
