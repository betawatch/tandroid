// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w4a extends d6a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ x4a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4a(x4a x4aVar, Context context, w5a w5aVar, View view, q5a q5aVar, ysb ysbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(x4aVar.e, context, w5aVar, view, q5aVar, ysbVar);
        this.T = x4aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // d6a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
