// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yx8 extends gma {
    public final /* synthetic */ zx8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx8(zx8 zx8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = zx8Var;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            am.g3(new bk8(this, vn6Var, i, (byte) 28), 250L);
        }
    }
}
