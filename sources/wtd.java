// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wtd extends bxa {
    public final /* synthetic */ ytd T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wtd(ytd ytdVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = ytdVar;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = fv6Var.m();
            jud judVar = this.T2.a;
            if (m == 1) {
                judVar.q0.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                judVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
            }
        }
    }
}
