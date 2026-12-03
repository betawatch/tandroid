// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9b implements oic, pic {
    public final /* synthetic */ StickersActivity a;

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (cecVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((k9b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((cec) obj, (View) obj2);
    }
}
