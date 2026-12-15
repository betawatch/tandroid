// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdb implements xmc, ymc {
    public final /* synthetic */ StickersActivity a;

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (iicVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.s0((odb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.m0((iic) obj, (View) obj2);
    }
}
