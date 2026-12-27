// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xs7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public xs7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = vh7.X1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
