// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xr8 extends bob {
    public final /* synthetic */ yr8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr8(yr8 yr8Var, Context context, Object obj, TLObject tLObject, krd krdVar) {
        super(context, obj, tLObject, krdVar);
        this.p2 = yr8Var;
    }

    @Override // bob, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
