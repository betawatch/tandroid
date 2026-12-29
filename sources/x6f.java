// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x6f extends URLSpan {
    public final oke a;

    public x6f(String str, oke okeVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = okeVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        f21.r(view.getContext(), Uri.parse(getURL()), true, true);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        oke okeVar = this.a;
        if (okeVar != null) {
            okeVar.a(textPaint);
        }
        textPaint.setUnderlineText(true);
    }
}
