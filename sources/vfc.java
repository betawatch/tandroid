// default package

import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class vfc extends URLSpan {
    public final boolean a;
    public final cub b;
    public TLObject c;
    public String d;

    public vfc(String str, cub cubVar) {
        super(str != null ? str.replace((char) 8238, ' ') : str);
        this.a = false;
        this.b = cubVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        String url = getURL();
        if (!url.startsWith("@")) {
            l11.u(view.getContext(), url);
        } else {
            l11.r(view.getContext(), Uri.parse("https://t.me/".concat(url.substring(1))), true, true);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        cub cubVar = this.b;
        if (cubVar != null) {
            cubVar.a(textPaint);
        }
        textPaint.setUnderlineText(i == color && !this.a);
    }

    public vfc(String str, int i) {
        this(str, (cub) null);
        this.a = true;
    }

    public vfc(String str) {
        this(str, (cub) null);
    }
}
