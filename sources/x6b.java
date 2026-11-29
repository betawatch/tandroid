// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6b implements pfc, qfc {
    public final /* synthetic */ StickersActivity a;

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (ebcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((m6b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((ebc) obj, (View) obj2);
    }
}
