// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y59 extends tva {
    public final /* synthetic */ z59 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y59(z59 z59Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = z59Var;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cm.g3(new k39(this, cu6Var, i, (byte) 12), 250L);
        }
    }
}
