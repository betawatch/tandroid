// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ww extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww(xw xwVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = xwVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        xw xwVar = this.b;
        switch (b) {
            case 0:
                o oVar = xwVar.c;
                String url = getURL();
                na6 na6Var = oVar.b;
                nw nwVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, na6Var == null ? null : new hu(oVar, nwVar, na6Var));
                break;
            default:
                xwVar.c.O(getURL(), null, null);
                break;
        }
    }
}
