// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zb3 extends tpa {
    public final /* synthetic */ ac3 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb3(ac3 ac3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ac3Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.h3(new qy2(this, kp6Var, i), 250L);
        }
    }
}
