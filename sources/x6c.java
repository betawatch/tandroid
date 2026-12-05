// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x6c extends ka {
    public final TLRPC.TL_forumTopic c;

    public x6c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x6c.class == obj.getClass()) {
            x6c x6cVar = (x6c) obj;
            int i = this.a;
            if (i == x6cVar.a && i == 0 && this.c.id == x6cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
