// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wfb implements aqc, bqc {
    public final /* synthetic */ StickersActivity a;

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (ykcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.s0((lfb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((ykc) obj, (View) obj2);
    }
}
