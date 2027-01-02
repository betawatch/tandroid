// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ze2 implements ed2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ nf2 b;

    public ze2(nf2 nf2Var, TLObject tLObject) {
        this.b = nf2Var;
        this.a = tLObject;
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
        this.b.E0(w8dVar);
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = klbVar;
            channelParticipant.banned_rights = mlbVar;
            channelParticipant.rank = str;
            this.b.M0(channelParticipant, klbVar, mlbVar);
        }
    }
}
