// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v7c {
    public TLRPC.TL_forumTopic a;
    public d0a b;
    public final /* synthetic */ z7c c;

    public v7c(z7c z7cVar) {
        this.c = z7cVar;
    }

    public final long a() {
        d0a d0aVar = this.b;
        if (d0aVar != null) {
            return d0aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = z7c.r0;
        return this.c.c ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
