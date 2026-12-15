// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydb implements vmc, wmc {
    public final /* synthetic */ StickersActivity a;

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (gicVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.s0((ndb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.m0((gic) obj, (View) obj2);
    }
}
