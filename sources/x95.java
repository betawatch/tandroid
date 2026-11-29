// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x95 implements fe, vx5 {
    public final /* synthetic */ ea5 a;

    public /* synthetic */ x95(ea5 ea5Var) {
        this.a = ea5Var;
    }

    @Override // vx5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        db5 db5Var = this.a.b;
        be2 be2Var = db5Var.T2;
        k5 k5Var = db5Var.n1;
        if (be2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject Y1 = z4 ? ye7.t1(k5Var.a).Y1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? ye7.t1(k5Var.a).N0(Long.valueOf(inputPeer.chat_id)) : ye7.t1(k5Var.a).N0(Long.valueOf(inputPeer.channel_id));
            if (!db5Var.T2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                db5Var.v2 = Y1;
                return;
            }
            db5Var.d1().k(0L, 37, Y1, db5Var.S2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                db5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                db5Var.u2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                db5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            db5Var.R2 = inputPeer;
            TLRPC.ChatFull O0 = ye7.t1(k5Var.a).O0(db5Var.a1());
            if (O0 != null) {
                O0.groupcall_default_join_as = db5Var.u2;
                boolean z5 = O0 instanceof TLRPC.TL_chatFull;
                int i = O0.flags;
                if (z5) {
                    O0.flags = i | 32768;
                } else {
                    O0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = ye7.m1(db5Var.S2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new dg2((byte) 0));
            db5Var.F1();
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ea5 ea5Var = this.a;
        db5 db5Var = ea5Var.b;
        be2 be2Var = db5Var.T2;
        k5 k5Var = db5Var.n1;
        if (be2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull O0 = ye7.t1(i2).O0(db5Var.a1());
            if (O0 != null) {
                O0.flags &= -2097153;
                O0.call = null;
                op7.f(i3).k(op7.v2, Long.valueOf(db5Var.a1()), Long.valueOf(db5Var.T2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            be2 be2Var2 = db5Var.T2;
            discardgroupcall.call = be2Var2.h(be2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new o35(ea5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        db5Var.dismiss();
        op7.e().k(op7.u2, new Object[0]);
    }
}
