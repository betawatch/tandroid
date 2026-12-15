// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wl7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public wl7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = ab7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
