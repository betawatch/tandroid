// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w9c extends na {
    public final TLRPC.TL_forumTopic c;

    public w9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w9c.class == obj.getClass()) {
            w9c w9cVar = (w9c) obj;
            int i = this.a;
            if (i == w9cVar.a && i == 0 && this.c.id == w9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
