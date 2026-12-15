// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x8a extends faa {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ y8a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8a(y8a y8aVar, Context context, x9a x9aVar, View view, r9a r9aVar, rxb rxbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(y8aVar.e, context, x9aVar, view, r9aVar, rxbVar);
        this.T = y8aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // faa, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
