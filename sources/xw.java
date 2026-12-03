// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xw extends URLSpan {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xw(yw ywVar, String str, byte b) {
        super(str);
        this.a = b;
        this.b = ywVar;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.a;
        yw ywVar = this.b;
        switch (b) {
            case 0:
                o oVar = ywVar.c;
                String url = getURL();
                pa6 pa6Var = oVar.b;
                ow owVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, pa6Var == null ? null : new iu(oVar, owVar, pa6Var));
                break;
            default:
                ywVar.c.O(getURL(), null, null);
                break;
        }
    }
}
