// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zm7 {
    public final long a;
    public final iic b;
    public final iic c;

    public zm7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = dc7.Y1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
