// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vjc {
    public TLRPC.TL_forumTopic a;
    public paa b;
    public final /* synthetic */ zjc c;

    public vjc(zjc zjcVar) {
        this.c = zjcVar;
    }

    public final long a() {
        paa paaVar = this.b;
        if (paaVar != null) {
            return paaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = zjc.u0;
        return this.c.c ? im3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
