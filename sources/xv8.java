// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xv8 implements zd2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ksb b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ ProfileActivity e;

    public xv8(ProfileActivity profileActivity, int i, ksb ksbVar, boolean z, boolean[] zArr) {
        this.e = profileActivity;
        this.a = i;
        this.b = ksbVar;
        this.c = z;
        this.d = zArr;
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
        ProfileActivity profileActivity = this.e;
        profileActivity.P.m(-profileActivity.i1, s8dVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        lqb lqbVar;
        boolean z;
        TLRPC.ChannelParticipant tL_channelParticipant;
        int i2 = 0;
        ksb ksbVar = this.b;
        ProfileActivity profileActivity = this.e;
        int i3 = this.a;
        if (i3 == 0) {
            if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) ksbVar;
                if (i == 1) {
                    tL_channelParticipant = new TLRPC.TL_channelParticipantAdmin();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                    tL_channelParticipant.flags |= 4;
                } else {
                    tL_channelParticipant = new TLRPC.TL_channelParticipant();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                }
                tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                tL_chatChannelParticipant.channelParticipant.peer = new wnc();
                TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                channelParticipant.peer.user_id = ksbVar.user_id;
                channelParticipant.date = ksbVar.date;
                channelParticipant.banned_rights = tL_chatBannedRights;
                channelParticipant.admin_rights = jqbVar;
                channelParticipant.rank = str;
            } else if (ksbVar != null) {
                ksb msbVar = i == 1 ? new msb() : new lsb();
                msbVar.user_id = ksbVar.user_id;
                msbVar.date = ksbVar.date;
                msbVar.inviter_id = ksbVar.inviter_id;
                int indexOf = profileActivity.y2.participants.participants.indexOf(ksbVar);
                if (indexOf >= 0) {
                    profileActivity.y2.participants.participants.set(indexOf, msbVar);
                }
            }
            if (i != 1 || this.c) {
                return;
            }
            this.d[0] = true;
            return;
        }
        if (i3 == 1 && i == 0 && profileActivity.I2.megagroup && (lqbVar = profileActivity.y2) != null && lqbVar.participants != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= profileActivity.y2.participants.participants.size()) {
                    z = false;
                    break;
                } else {
                    if (z77.G1(((TLRPC.TL_chatChannelParticipant) profileActivity.y2.participants.participants.get(i4)).channelParticipant.peer) == ksbVar.user_id) {
                        lqb lqbVar2 = profileActivity.y2;
                        lqbVar2.participants_count--;
                        lqbVar2.participants.participants.remove(i4);
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            lqb lqbVar3 = profileActivity.y2;
            if (lqbVar3 != null && lqbVar3.participants != null) {
                while (true) {
                    if (i2 >= profileActivity.y2.participants.participants.size()) {
                        break;
                    }
                    if (profileActivity.y2.participants.participants.get(i2).user_id == ksbVar.user_id) {
                        profileActivity.y2.participants.participants.remove(i2);
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            if (z) {
                profileActivity.z4(true);
                profileActivity.C4();
                profileActivity.d.f();
            }
        }
    }
}
