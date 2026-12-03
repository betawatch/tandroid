// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb5 implements md, vz5 {
    public final /* synthetic */ ec5 a;

    public /* synthetic */ xb5(ec5 ec5Var) {
        this.a = ec5Var;
    }

    @Override // vz5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        dd5 dd5Var = this.a.b;
        le2 le2Var = dd5Var.P2;
        k5 k5Var = dd5Var.j1;
        if (le2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject X1 = z4 ? yg7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? yg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id)) : yg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            if (!dd5Var.P2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                dd5Var.r2 = X1;
                return;
            }
            dd5Var.X0().k(0L, 37, X1, dd5Var.O2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                dd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                dd5Var.q2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                dd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            dd5Var.N2 = inputPeer;
            TLRPC.ChatFull N0 = yg7.s1(k5Var.a).N0(dd5Var.U0());
            if (N0 != null) {
                N0.groupcall_default_join_as = dd5Var.q2;
                boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                int i = N0.flags;
                if (z5) {
                    N0.flags = i | 32768;
                } else {
                    N0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = yg7.l1(dd5Var.O2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new ng2((byte) 0));
            dd5Var.z1();
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ec5 ec5Var = this.a;
        dd5 dd5Var = ec5Var.b;
        le2 le2Var = dd5Var.P2;
        k5 k5Var = dd5Var.j1;
        if (le2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = yg7.s1(i2).N0(dd5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                ds7.f(i3).k(ds7.v2, Long.valueOf(dd5Var.U0()), Long.valueOf(dd5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            le2 le2Var2 = dd5Var.P2;
            discardgroupcall.call = le2Var2.h(le2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new f55(ec5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        dd5Var.dismiss();
        ds7.e().k(ds7.u2, new Object[0]);
    }
}
