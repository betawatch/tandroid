// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class vq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar == null || user == null) {
            return;
        }
        String r = rgc.r(user);
        if (!user.bot || !user.bot_can_edit) {
            p31.b0(eVar).t(gl.T2(ue6.a0(null, null, 2131753037, r)), null).j();
            return;
        }
        String M0 = ue6.M0(2131753036, null);
        String M02 = ue6.M0(2131748920, null);
        uq0 uq0Var = new uq0(i, user, (byte) 0);
        pz4 pz4Var = pz4.o2;
        lz4 lz4Var = new lz4();
        lz4Var.a = M0;
        lz4Var.b = M02;
        lz4Var.c = uq0Var;
        pz4.Z0(eVar, false, null, lz4Var);
    }
}
