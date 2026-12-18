// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xga extends eia {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ yga W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xga(yga ygaVar, Context context, yha yhaVar, View view, rha rhaVar, f6c f6cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(ygaVar.e, context, yhaVar, view, rhaVar, f6cVar);
        this.W = ygaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // eia, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
