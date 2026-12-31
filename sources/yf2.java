// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yf2 implements bg2 {
    public final /* synthetic */ ig2 a;

    public yf2(ig2 ig2Var) {
        this.a = ig2Var;
    }

    @Override // bg2
    public final void c(long j, TLObject tLObject) {
        ig2 ig2Var = this.a;
        bm6 bm6Var = ig2Var.N;
        ArrayList arrayList = ig2Var.I;
        if (bm6Var.f(j) == null) {
            cg2 I0 = ig2Var.I0();
            arrayList.add(tLObject);
            ig2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new of2(ig2Var, ig2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ig2Var.L0(I0);
        }
    }

    @Override // bg2
    public final void d(long j) {
        ig2 ig2Var = this.a;
        bm6 bm6Var = ig2Var.N;
        ArrayList arrayList = ig2Var.I;
        if (bm6Var.f(j) == null) {
            cg2 I0 = ig2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                wnc wncVar = new wnc();
                tL_channelParticipantBanned.peer = wncVar;
                wncVar.user_id = j;
            } else {
                snc sncVar = new snc();
                tL_channelParticipantBanned.peer = sncVar;
                sncVar.channel_id = -j;
            }
            tL_channelParticipantBanned.date = ig2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = zhf.h(ig2Var.getAccountInstance().a).n;
            ig2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            ig2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new of2(ig2Var, ig2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ig2Var.L0(I0);
        }
    }

    @Override // bg2
    public final void a(s8d s8dVar) {
    }

    @Override // bg2
    public final void b(long j) {
    }
}
