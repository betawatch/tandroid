// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wf2 implements wd2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ lg2 b;

    public wf2(lg2 lg2Var, TLObject tLObject) {
        this.b = lg2Var;
        this.a = tLObject;
    }

    @Override // wd2
    public final void a(TLRPC.User user) {
        this.b.v0(user);
    }

    @Override // wd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.D0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
