// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class vq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = ogc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            p31.b0(eVar).t(gl.T2(ve6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = ve6.M0(2131753036, null);
        String M02 = ve6.M0(2131748920, null);
        uq0 uq0Var = new uq0(i, user, (byte) 0);
        qz4 qz4Var = qz4.o2;
        mz4 mz4Var = new mz4();
        mz4Var.a = M0;
        mz4Var.b = M02;
        mz4Var.c = uq0Var;
        qz4.Z0(eVar, false, null, mz4Var);
    }
}
