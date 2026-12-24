// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yaa extends fca {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ zaa T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yaa(zaa zaaVar, Context context, yba ybaVar, View view, sba sbaVar, k0c k0cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(zaaVar.e, context, ybaVar, view, sbaVar, k0cVar);
        this.T = zaaVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // fca, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
