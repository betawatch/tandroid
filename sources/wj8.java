// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wj8 extends qeb {
    public final /* synthetic */ xj8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj8(xj8 xj8Var, Context context, Object obj, TLObject tLObject, ayb aybVar) {
        super(context, obj, tLObject, aybVar);
        this.m2 = xj8Var;
    }

    @Override // qeb, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
