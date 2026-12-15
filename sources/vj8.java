// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vj8 extends peb {
    public final /* synthetic */ wj8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj8(wj8 wj8Var, Context context, Object obj, TLObject tLObject, yxb yxbVar) {
        super(context, obj, tLObject, yxbVar);
        this.m2 = wj8Var;
    }

    @Override // peb, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
