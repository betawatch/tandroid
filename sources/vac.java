// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vac extends URLSpan {
    public final hpb a;

    public vac(String str, hpb hpbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = hpbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        n01.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        hpb hpbVar = this.a;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
