// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x4a extends e6a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ y4a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4a(y4a y4aVar, Context context, x5a x5aVar, View view, r5a r5aVar, atb atbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(y4aVar.e, context, x5aVar, view, r5aVar, atbVar);
        this.T = y4aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // e6a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
