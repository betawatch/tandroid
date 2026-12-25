// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vk5 extends jwa {
    public final /* synthetic */ ul5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk5(ul5 ul5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = ul5Var;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = jv6Var.m();
            ul5 ul5Var = this.T2;
            if (m == 1) {
                ul5Var.Y0().m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                ul5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
            }
        }
    }
}
