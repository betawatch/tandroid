// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class xac extends URLSpan {
    public final boolean a;
    public final hpb b;
    public TLObject c;
    public String d;

    public xac(String str, hpb hpbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = hpbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            n01.u(view.getContext(), url);
        } else {
            n01.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        hpb hpbVar = this.b;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public xac(String str, int i) {
        this(str, (hpb) null);
        this.a = true;
    }

    public xac(String str) {
        this(str, (hpb) null);
    }
}
