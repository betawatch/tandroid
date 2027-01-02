// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ye2 implements ed2 {
    public final /* synthetic */ TLObject a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nf2 d;

    public ye2(nf2 nf2Var, TLObject tLObject, long j, boolean z) {
        this.d = nf2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
        this.d.E0(w8dVar);
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = klbVar;
            channelParticipant.banned_rights = mlbVar;
            channelParticipant.rank = str;
        }
        nf2 nf2Var = this.d;
        gf2 gf2Var = nf2Var.p1;
        if (gf2Var != null) {
            long j = this.b;
            if (i == 1) {
                gf2Var.a(j);
            } else {
                gf2Var.b(j, tLObject);
            }
        }
        if (this.c) {
            nf2Var.removeSelfFromStack();
        }
    }
}
