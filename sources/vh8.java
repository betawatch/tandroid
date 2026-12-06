// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vh8 extends icb {
    public final /* synthetic */ wh8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh8(wh8 wh8Var, Context context, Object obj, TLObject tLObject, nvb nvbVar) {
        super(context, obj, tLObject, nvbVar);
        this.m2 = wh8Var;
    }

    @Override // icb, qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
