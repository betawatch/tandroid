// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb5 implements nd, xz5 {
    public final /* synthetic */ gc5 a;

    public /* synthetic */ zb5(gc5 gc5Var) {
        this.a = gc5Var;
    }

    @Override // xz5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        fd5 fd5Var = this.a.b;
        me2 me2Var = fd5Var.P2;
        k5 k5Var = fd5Var.j1;
        if (me2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject X1 = z4 ? ah7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? ah7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id)) : ah7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            if (!fd5Var.P2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                fd5Var.r2 = X1;
                return;
            }
            fd5Var.X0().k(0L, 37, X1, fd5Var.O2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                fd5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                fd5Var.q2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                fd5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            fd5Var.N2 = inputPeer;
            TLRPC.ChatFull N0 = ah7.s1(k5Var.a).N0(fd5Var.U0());
            if (N0 != null) {
                N0.groupcall_default_join_as = fd5Var.q2;
                boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                int i = N0.flags;
                if (z5) {
                    N0.flags = i | 32768;
                } else {
                    N0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = ah7.l1(fd5Var.O2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new og2((byte) 0));
            fd5Var.z1();
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        gc5 gc5Var = this.a;
        fd5 fd5Var = gc5Var.b;
        me2 me2Var = fd5Var.P2;
        k5 k5Var = fd5Var.j1;
        if (me2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ah7.s1(i2).N0(fd5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                es7.f(i3).k(es7.v2, Long.valueOf(fd5Var.U0()), Long.valueOf(fd5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            me2 me2Var2 = fd5Var.P2;
            discardgroupcall.call = me2Var2.h(me2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new h55(gc5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        fd5Var.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }
}
