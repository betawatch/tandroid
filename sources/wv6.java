// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wv6 implements sh6 {
    public final /* synthetic */ fw6 a;

    public wv6(fw6 fw6Var) {
        this.a = fw6Var;
    }

    @Override // sh6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.q0(tL_chatInviteExported);
    }

    @Override // sh6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        fw6 fw6Var = this.a;
        ArrayList arrayList = fw6Var.m0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            fw6Var.m0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        fw6Var.v0(true);
                        return;
                    } else {
                        xv6 s0 = fw6Var.s0();
                        arrayList.remove(i);
                        fw6Var.n0.add(0, tL_chatInviteExported2);
                        fw6Var.u0(s0);
                        return;
                    }
                }
            }
        }
    }

    @Override // sh6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            cm.g3(new ps6((Object) this, (Object) tLObject, (byte) 9), 200L);
        }
    }
}
