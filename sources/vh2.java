// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vh2 implements uf2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ ji2 b;

    public vh2(ji2 ji2Var, TLObject tLObject) {
        this.b = ji2Var;
        this.a = tLObject;
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
        this.b.x0(user);
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.F0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
