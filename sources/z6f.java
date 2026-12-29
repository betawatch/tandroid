// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class z6f extends URLSpan {
    public final boolean a;
    public final oke b;
    public TLObject c;
    public String d;

    public z6f(String str, oke okeVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = okeVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            f21.u(view.getContext(), url);
        } else {
            f21.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        oke okeVar = this.b;
        if (okeVar != null) {
            okeVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public z6f(String str, int i) {
        this(str, (oke) null);
        this.a = true;
    }

    public z6f(String str) {
        this(str, (oke) null);
    }
}
