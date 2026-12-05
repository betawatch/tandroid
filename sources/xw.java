// default package

import android.text.style.URLSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                za6 za6Var = oVar.b;
                ow owVar = oVar.d;
                HashSet hashSet = o.d1;
                oVar.O(url, null, za6Var == null ? null : new iu(oVar, owVar, za6Var));
                break;
            default:
                ywVar.c.O(getURL(), null, null);
                break;
        }
    }
}
