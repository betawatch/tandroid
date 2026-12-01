// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wu8 extends jja {
    public final /* synthetic */ xu8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu8(xu8 xu8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = xu8Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new yr8(this, fl6Var, i, (byte) 15), 250L);
        }
    }
}
