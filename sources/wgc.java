// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class wgc extends URLSpan {
    public final boolean a;
    public final fvb b;
    public TLObject c;
    public String d;

    public wgc(String str, fvb fvbVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = fvbVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            v11.u(view.getContext(), url);
        } else {
            v11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        fvb fvbVar = this.b;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public wgc(String str, int i) {
        this(str, (fvb) null);
        this.a = true;
    }

    public wgc(String str) {
        this(str, (fvb) null);
    }
}
