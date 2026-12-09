// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v8c {
    public TLRPC.TL_forumTopic a;
    public j1a b;
    public final /* synthetic */ z8c c;

    public v8c(z8c z8cVar) {
        this.c = z8cVar;
    }

    public final long a() {
        j1a j1aVar = this.b;
        if (j1aVar != null) {
            return j1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = z8c.r0;
        return this.c.c ? gi3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
