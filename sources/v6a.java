// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v6a extends c8a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ w6a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6a(w6a w6aVar, Context context, v7a v7aVar, View view, p7a p7aVar, hvb hvbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(w6aVar.e, context, v7aVar, view, p7aVar, hvbVar);
        this.T = w6aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // c8a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
