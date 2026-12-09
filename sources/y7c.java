// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y7c extends na {
    public final TLRPC.TL_forumTopic c;

    public y7c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y7c.class == obj.getClass()) {
            y7c y7cVar = (y7c) obj;
            int i = this.a;
            if (i == y7cVar.a && i == 0 && this.c.id == y7cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
