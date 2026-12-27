// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xq8 extends cnb {
    public final /* synthetic */ yq8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq8(yq8 yq8Var, Context context, Object obj, TLObject tLObject, bqd bqdVar) {
        super(context, obj, tLObject, bqdVar);
        this.p2 = yq8Var;
    }

    @Override // cnb, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
