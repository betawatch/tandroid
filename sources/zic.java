// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zic extends na {
    public final TLRPC.TL_forumTopic c;

    public zic(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zic.class == obj.getClass()) {
            zic zicVar = (zic) obj;
            int i = this.a;
            if (i == zicVar.a && i == 0 && this.c.id == zicVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
