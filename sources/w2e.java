// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w2e {
    public TLRPC.TL_forumTopic a;
    public iaa b;
    public final /* synthetic */ a3e c;

    public w2e(a3e a3eVar) {
        this.c = a3eVar;
    }

    public final long a() {
        iaa iaaVar = this.b;
        if (iaaVar != null) {
            return iaaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = a3e.u0;
        return this.c.c ? cm3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
