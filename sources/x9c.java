// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x9c extends na {
    public final TLRPC.TL_forumTopic c;

    public x9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || x9c.class != obj.getClass()) {
            return false;
        }
        x9c x9cVar = (x9c) obj;
        if (this.a != x9cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        return tL_forumTopic2 == null || (tL_forumTopic = x9cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id;
    }
}
