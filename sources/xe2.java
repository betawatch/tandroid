// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xe2 implements ed2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ nf2 f;

    public xe2(nf2 nf2Var, int i, long j, int i2, boolean z, boolean[] zArr) {
        this.f = nf2Var;
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = z;
        this.e = zArr;
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
        this.f.E0(w8dVar);
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        nf2 nf2Var = this.f;
        ArrayList arrayList = nf2Var.I;
        long j = this.b;
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1 && i == 0) {
                nf2Var.H0(j);
                return;
            }
            return;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i3);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                if (n57.G1(((TLRPC.ChannelParticipant) tLObject).peer) == j) {
                    TLRPC.ChannelParticipant tL_channelParticipantAdmin = i == 1 ? new TLRPC.TL_channelParticipantAdmin() : new TLRPC.TL_channelParticipant();
                    tL_channelParticipantAdmin.admin_rights = klbVar;
                    tL_channelParticipantAdmin.banned_rights = mlbVar;
                    tL_channelParticipantAdmin.inviter_id = nf2Var.getUserConfig().e();
                    if (j > 0) {
                        umc umcVar = new umc();
                        tL_channelParticipantAdmin.peer = umcVar;
                        umcVar.user_id = j;
                    } else {
                        qmc qmcVar = new qmc();
                        tL_channelParticipantAdmin.peer = qmcVar;
                        qmcVar.channel_id = -j;
                    }
                    tL_channelParticipantAdmin.date = this.c;
                    tL_channelParticipantAdmin.flags |= 4;
                    tL_channelParticipantAdmin.rank = str;
                    arrayList.set(i3, tL_channelParticipantAdmin);
                }
            } else if (tLObject instanceof qnb) {
                qnb qnbVar = (qnb) tLObject;
                qnb snbVar = i == 1 ? new snb() : new rnb();
                snbVar.user_id = qnbVar.user_id;
                snbVar.date = qnbVar.date;
                snbVar.inviter_id = qnbVar.inviter_id;
                int indexOf = nf2Var.r.participants.participants.indexOf(qnbVar);
                if (indexOf >= 0) {
                    nf2Var.r.participants.participants.set(indexOf, snbVar);
                }
                nf2Var.C0();
            }
            i3++;
        }
        if (i != 1 || this.d) {
            return;
        }
        this.e[0] = true;
    }
}
