// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yj8 extends seb {
    public final /* synthetic */ zj8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj8(zj8 zj8Var, Context context, Object obj, TLObject tLObject, cyb cybVar) {
        super(context, obj, tLObject, cybVar);
        this.m2 = zj8Var;
    }

    @Override // seb, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
