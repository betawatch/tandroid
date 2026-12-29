// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vdb implements sbf, tbf {
    public final /* synthetic */ StickersActivity a;

    public /* synthetic */ vdb(StickersActivity stickersActivity) {
        this.a = stickersActivity;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (v6fVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((kdb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.t0((v6f) obj, (View) obj2);
    }
}
